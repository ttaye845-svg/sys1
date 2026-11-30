# System 4: ECバックエンド — 注文・在庫・決済(4週・約40時間)

> 方針: System 2 の発展。「複数の責務を分けて、分けたことで生まれる問題(分散・非同期・重複)を解く」課題。コードは書かない。設計判断は ADR に残す。

## 全体像

| モジュール | 責務 | 持つデータ |
|---|---|---|
| order | 注文の受付・状態管理・Saga進行 | orders, saga_state |
| inventory | 在庫の引当・解放 | stocks, reservations |
| payment | 決済の実行・照会 | payments |
| 共通 | イベント定義・基盤 | (契約のみ) |

Step 4-1: 1プロセス内のモジュール分割 → Step 4-3: プロセス分離 + メッセージング

## 注文フロー(Saga)

| 順 | 担当 | 処理 | 成功時 | 失敗時の補償 |
|---|---|---|---|---|
| 1 | order | 注文を PENDING で作成 | → 2 | — |
| 2 | inventory | 在庫を引当(reservation 作成) | → 3 | 注文を REJECTED に |
| 3 | payment | 決済を実行 | → 4 | **2の引当を解放**、注文を REJECTED に |
| 4 | order | 注文を CONFIRMED に | 完了 | — |
| 例外 | payment | 決済がタイムアウト | 状態「不明」→照会して確定 | 確定するまで保留 |

---

## Step 4-1: モジュール分割とヘキサゴナル設計(約9時間)

### モジュール構成

| モジュール | 内容 | 依存してよい先 |
|---|---|---|
| `*-domain` | 純粋なJava。エンティティ・ルール・ポート(interface) | なし(JDK のみ) |
| `*-application` | ユースケース(ポートの利用) | domain |
| `*-adapter-*` | Web / JPA / 外部決済クライアント | application, domain |
| `bootstrap` | Spring 組み立て | すべて |

### ポート(例)

| 方向 | ポート | 実装アダプタ |
|---|---|---|
| 入力 | 注文を受け付けるユースケース | REST controller |
| 出力 | 在庫を引き当てるポート | まずインメモリ → 後でJPA/メッセージ |
| 出力 | 決済ポート | **スタブ**(成功/失敗/タイムアウトを切替可能) |

### 決済スタブの仕様

| モード | 挙動 |
|---|---|
| 成功 | 即時に成功を返す |
| 失敗 | 業務エラー(残高不足など)を返す |
| タイムアウト | 指定秒待って無応答 |
| ランダム | 設定した確率で失敗(後の実験用) |

### テストケース

| No | 対象 | 期待 |
|---|---|---|
| 1 | ArchUnit: domain が `org.springframework` / `jakarta.persistence` を import していない | 違反0 |
| 2 | ArchUnit: モジュール間は公開API経由のみ | 違反0 |
| 3 | ドメインロジックのテスト | Spring を起動せず、全体数秒で終わる |
| 4 | ユースケース: 注文受付(各ポートをインメモリ実装) | 正常系・在庫不足・決済失敗が通る |
| 5 | 決済スタブの4モード | それぞれ期待通り |

### 完了条件
- [ ] ArchUnit テストが緑
- [ ] README に構成図(ポート/アダプタ)が1枚
- [ ] ADR-001: 「なぜこの分割か」(1ページ。却下案を1つ以上)
- [ ] `git tag sys4-step1`

### 調べるキーワード
`Hexagonal Architecture Ports and Adapters` / `ArchUnit` / `Maven マルチモジュール` / `ADR Architecture Decision Record`

---

## Step 4-2: 冪等性と Saga(約12時間)

### 冪等キーの仕様

| 状況 | 仕様 |
|---|---|
| ヘッダ | `Idempotency-Key: <UUID等>` を POST /orders で受ける |
| 初回 | 処理して結果を保存 |
| 同じキーの再送(完了後) | **同じレスポンス**(同じ注文ID)を返す。再処理しない |
| 同じキーが処理中 | 待つ or 409。どちらかを決める |
| 同じキーで中身が違う | 422 などで拒否 |
| キーなし | 400 or 警告のみ(決める) |
| 保存期間 | 24時間(期限後は削除してよい) |

### Saga 状態表

| Saga 状態 | 意味 | 次の遷移 |
|---|---|---|
| STARTED | 注文受付 | 引当へ |
| STOCK_RESERVED | 引当済み | 決済へ |
| PAID | 決済済み | 確定へ |
| COMPENSATING | 補償中 | 完了→FAILED |
| COMPLETED | 完了 | 終端 |
| FAILED | 失敗(補償済み) | 終端 |
| UNKNOWN | 決済結果が不明 | 照会後に PAID か補償へ |

### 失敗パターンの表(全パターンをテストする)

| パターン | 状況 | 最終状態 |
|---|---|---|
| F1 | 在庫不足 | 注文 REJECTED、引当なし |
| F2 | 決済失敗 | 注文 REJECTED、**引当が解放されている** |
| F3 | 決済タイムアウト→照会で成功 | 注文 CONFIRMED |
| F4 | 決済タイムアウト→照会で失敗 | 注文 REJECTED、引当解放 |
| F5 | 補償(引当解放)自体が失敗 | 再試行され、最終的に解放される |
| F6 | Saga の途中でプロセスが落ちる | 再起動後に続行 or 補償 |

### テストケース

| No | 状況 | 期待 |
|---|---|---|
| 1 | 同じキーで同時100リクエスト | **注文は1件だけ**。全レスポンスが同一 |
| 2 | 同じキーを完了後に再送 | 同じレスポンス |
| 3 | 同じキー・違う本文 | 拒否 |
| 4 | F1〜F6 それぞれ | 表の最終状態、かつ在庫・金額に矛盾なし |
| 5 | 各ステップの間に例外を注入(Fault Injection) | 中間状態が永久に残らない |
| 6 | 整合性チェック: 「在庫の総数 = 初期 − 確定注文の合計」 | 常に成り立つ |

### 完了条件
- [ ] F1〜F6 のシナリオテストが緑
- [ ] 整合性チェッカー(在庫・注文・決済を突合する関数/スクリプト)がある
- [ ] ADR-002: オーケストレーション型 vs コレオグラフィ型の選択理由
- [ ] `git tag sys4-step2`

### 調べるキーワード
`Saga パターン` / `Idempotency Key (Stripe)` / `補償トランザクション` / `Fault Injection`

---

## Step 4-3: 非同期メッセージングと Transactional Outbox(約10時間)

### プロセス構成

| プロセス | 役割 |
|---|---|
| order-service | API + Saga 進行 |
| inventory-service | 引当/解放を処理 |
| payment-service | 決済を処理 |
| Kafka(または RabbitMQ) | イベントのやり取り |
| PostgreSQL ×(サービスごと or スキーマ分離) | 各サービスのDB |

### イベント定義(契約)

| イベント | 発行元 | 主な項目 | 受信側の処理 |
|---|---|---|---|
| OrderCreated | order | orderId, items, eventId | inventory が引当 |
| StockReserved / StockRejected | inventory | orderId, eventId | order が次へ or 却下 |
| PaymentRequested | order | orderId, amount | payment が決済 |
| PaymentSucceeded / PaymentFailed | payment | orderId | order が確定 or 補償 |
| StockReleaseRequested | order | orderId | inventory が解放 |

全イベントに `eventId`(一意)と `occurredAt` と **スキーマバージョン** を持たせる。

### Transactional Outbox

| 項目 | 内容 |
|---|---|
| 問題 | DB更新とKafka送信を別々にやると、片方だけ成功する可能性がある |
| 対策 | DB更新と同じトランザクションで outbox テーブルに「送るべきイベント」を書く |
| 発行 | 別のワーカーが outbox を読み、Kafka に送り、送信済みにする |
| 送信保証 | At-least-once(重複しうる) |

### 消費側の重複対策

| 項目 | 内容 |
|---|---|
| 処理済み管理 | `processed_events(eventId)` を持ち、同じ eventId はスキップ |
| 失敗メッセージ | N回失敗したら Dead Letter Topic へ |
| 再処理 | DLT のメッセージを手動で再投入できる手段(スクリプト or API) |

### テストケース(Testcontainers: Kafka + PostgreSQL)

| No | 状況 | 期待 |
|---|---|---|
| 1 | 注文 → 引当 → 決済 → 確定の E2E | CONFIRMED |
| 2 | 同じイベントを2回投入 | 結果は1回分と同じ |
| 3 | Kafka を停止 → 注文 → Kafka 復旧 | 未送信イベントが復旧後に欠落なく送られる |
| 4 | DB コミット後・Kafka 送信前にプロセスを落とす | 再起動後に送信される |
| 5 | 毎回失敗するメッセージ | DLT に入る。他のメッセージは詰まらない |
| 6 | DLT のメッセージを再投入 | 正常処理される |
| 7 | イベントにフィールドを追加(新バージョン) | 古い消費側が壊れない |
| 8 | 整合性チェッカー(Step 4-2)を全シナリオ後に実行 | 矛盾なし |

### 完了条件
- [ ] No.1〜8 が緑
- [ ] ADR-003: Kafka か RabbitMQ か(自分の用途での比較)
- [ ] `docker compose up` で全サービスが立つ
- [ ] `git tag sys4-step3`

### 調べるキーワード
`Transactional Outbox` / `Kafka consumer group offset` / `Dead Letter Topic` / `Spring Kafka` / `Debezium(参考)` / `スキーマ進化`

---

## Step 4-4: キャッシュ・検索・性能(約5時間) ※遅れたら最優先で削る

### キャッシュ仕様(商品参照)

| 項目 | 内容 |
|---|---|
| 方式 | Cache-Aside(読み取り時にキャッシュ→なければDB→キャッシュへ) |
| TTL | 10分(ジッタを加え、同時に切れないようにする) |
| 更新時 | 商品更新でキャッシュを無効化 |
| 障害時 | Redis が止まっても API は動く(遅くなるだけ) |
| スタンピード | 同じ商品の同時ミスでDBに殺到しない(単一フライト or ロック) |

### 検索(カーソル方式)

| 項目 | 内容 |
|---|---|
| 並び | 作成日時降順 + ID(同時刻の安定化) |
| 次ページ | 「最後の要素の位置」を表す不透明な文字列(カーソル)を返す |
| OFFSET の問題 | 深いページほど遅くなる。理由を README に |

### 計測

| 項目 | 内容 |
|---|---|
| データ | 100万件のダミー商品 |
| 道具 | `EXPLAIN ANALYZE` |
| 比較 | インデックスなし / あり、OFFSET / カーソル |

### テストケース

| No | 状況 | 期待 |
|---|---|---|
| 1 | キャッシュミス→ヒット | 2回目はDBを叩かない |
| 2 | 更新後に参照 | 新しい値 |
| 3 | Redis 停止中の参照 | 成功(DBから) |
| 4 | 同一商品に100同時リクエスト(ミス状態) | DB問い合わせ ≪ 100 |
| 5 | カーソルで全件を順に取得 | 取りこぼし0、重複0 |
| 6 | 5 の途中で新規データが追加される | 取りこぼし・重複が起きない |
| 7 | 100万件での検索 p95 | インデックス前の 1/10 以下 |

### 完了条件
- [ ] 改善前後の `EXPLAIN ANALYZE` が README にある
- [ ] `git tag sys4-step4`

### 調べるキーワード
`Redis Cache-Aside` / `Cache stampede` / `Keyset pagination (Seek method)` / `EXPLAIN ANALYZE` / `B-tree 複合インデックス`

---

## Step 4-5: CI/CD と観測性(約4時間)

### CI(GitHub Actions)

| 段階 | 内容 | 失敗時 |
|---|---|---|
| build | コンパイル | 赤 |
| test | 全テスト(Testcontainers含む) | 赤 |
| static analysis | SpotBugs / Checkstyle のどちらか | 赤(基準は自分で決める) |
| image | Dockerイメージ作成 | 赤 |

### 観測性

| 種類 | 内容 |
|---|---|
| ログ | JSON形式。`correlationId`、`orderId` を全行に |
| 相関ID | 入口で発番 → Kafka ヘッダ等で他サービスへ伝播 → 全サービスのログに出る |
| メトリクス | 注文作成数、決済失敗数、API レイテンシ(Micrometer → Prometheus) |
| ヘルス | liveness / readiness を分ける |
| ダッシュボード | Grafana 1枚(注文数、失敗率、p95) |

### テストケース / 確認項目

| No | 確認 | 期待 |
|---|---|---|
| 1 | PR を作る | CI が走る |
| 2 | わざとテストを落とす | CI が赤になる(その後戻す) |
| 3 | 1件の注文ログを `correlationId` で検索 | 3サービス横断で追える |
| 4 | Prometheus に注文メトリクスが出る | 数値が増える |
| 5 | DB を止める | readiness が落ち、liveness は生きている |

### 完了条件
- [ ] ダッシュボードのスクショが README にある
- [ ] 相関IDでログを追った手順を README に書いた
- [ ] `git tag sys4-step5`

### 調べるキーワード
`GitHub Actions` / `Micrometer Prometheus` / `MDC correlation id` / `Logback JSON` / `Grafana`
