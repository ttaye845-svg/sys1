# System 2: 在庫・注文管理 REST API(3週・約30時間)

> 方針: 仕様とテスト観点を書く。コードは書かない。Spring/JPA/Docker は初めてなので、各Stepの冒頭に「事前に学ぶこと」を置く。

## 事前準備(Step 2-1 の前に・約3時間)

| 項目 | やること |
|---|---|
| Spring Initializr | `start.spring.io` で Maven / Java 21 / Spring Web, Validation, Data JPA, PostgreSQL Driver, Flyway, Security を選んで雛形生成 |
| Docker | Docker Desktop(WSL2)を導入。`docker run hello-world` が動けばOK(Step 2-2 までに) |
| 読むもの | Spring Boot の Getting Started「Building a RESTful Web Service」 |

## 全体像

| 層 | 役割 | 置いてよいもの | 置いてはいけないもの |
|---|---|---|---|
| controller | HTTPの入出力 | リクエスト受付・DTO変換・ステータス決定 | 業務ルール・SQL |
| service | 業務処理・トランザクション | ルール判定・複数Repository操作 | HTTP の知識(HttpServletRequest等) |
| repository | DBアクセス | JPA Repository | 業務ルール |
| domain(entity) | 状態とルール | 状態遷移メソッド | 他層の import |

---

## Step 2-1: CRUD API と入力検証(約7時間)

### エンドポイント

| メソッド | パス | 概要 | 成功 | 主なエラー |
|---|---|---|---|---|
| POST | /products | 商品登録 | 201 + Location | 400(検証) / 409(SKU重複) |
| GET | /products/{id} | 取得 | 200 | 404 |
| GET | /products | 一覧(ページング) | 200 | 400(不正なページ指定) |
| PUT | /products/{id} | 更新 | 200 | 400 / 404 |
| DELETE | /products/{id} | 削除 | 204 | 404 |

### 商品のデータ

| 項目 | 型 | 制約 |
|---|---|---|
| id | 自動採番 | — |
| sku | 文字列 | 必須、英数とハイフン、3〜32文字、**一意** |
| name | 文字列 | 必須、1〜100文字 |
| price | 金額 | 必須、0より大きい、小数2桁まで |
| active | 真偽 | 既定 true |

### 一覧のクエリ

| パラメータ | 仕様 |
|---|---|
| page | 0以上、既定0 |
| size | 1〜100、既定20 |
| sort | `price` / `name` のみ許可、`,asc|desc` 指定。他は400 |
| name | 部分一致(任意) |

### エラーレスポンス(全API共通・RFC 7807 の形)

| 項目 | 内容 |
|---|---|
| status | HTTPステータス |
| title | 短い種別名 |
| detail | 人が読めるメッセージ |
| errors | 検証エラー時は、項目名とメッセージの配列 |

### 実装タスク
- [ ] DTO(リクエスト/レスポンス)と Entity を分ける
- [ ] Bean Validation で入力チェック
- [ ] 例外 → HTTPステータス変換を1か所にまとめる
- [ ] springdoc で OpenAPI を出す

### テストケース(`@WebMvcTest`)

| No | リクエスト | 期待 |
|---|---|---|
| 1 | 正常な商品を POST | 201、Location ヘッダ |
| 2 | name が空 / price が 0 / sku が不正 | 400、errors に該当項目 |
| 3 | 同じ sku を2回 POST | 409 |
| 4 | 存在しない id を GET / PUT / DELETE | 404 |
| 5 | size=0 / size=101 / sort=foo | 400 |
| 6 | 一覧で page,size,sort 指定 | 指定通りの並び・件数 |
| 7 | JSON が壊れている | 400(500にならない) |
| 8 | レスポンスに Entity 固有の項目(内部ID以外の管理項目)が漏れていない | DTOだけ |

### 完了条件
- [ ] 上表が緑
- [ ] Controller に try-catch がない
- [ ] `http://localhost:8080/swagger-ui` で仕様が見られる
- [ ] `git tag sys2-step1`

### 調べるキーワード
`@RestController @RequestMapping` / `@Valid @NotBlank @Size @DecimalMin` / `@RestControllerAdvice @ExceptionHandler` / `ProblemDetail` / `MockMvc` / `Pageable`

---

## Step 2-2: JPA と DBマイグレーション(約8時間)

### テーブル設計

| テーブル | 主な列 | 制約・インデックス |
|---|---|---|
| products | id, sku, name, price, active, created_at, updated_at | PK(id), UNIQUE(sku) |
| stocks | product_id, quantity, version | PK/FK(product_id)、`quantity >= 0` のCHECK |
| orders | id, user_id, status, total_amount, created_at | INDEX(user_id, created_at) |
| order_items | id, order_id, product_id, quantity, unit_price | FK(orders), FK(products)、INDEX(order_id) |

「なぜその制約・インデックスか」を README に1行ずつ書く。

### 実装タスク
- [ ] Flyway の `V1__...sql` 〜 でスキーマを作る(`ddl-auto` は `validate` か `none`)
- [ ] Entity を作り、Order ⇔ OrderItem の関連を設定
- [ ] **N+1 を意図的に再現**: 注文10件×明細各3件を取得 → SQL発行回数をログで数える
- [ ] `fetch join` または `EntityGraph` で解消し、発行回数を比較

### テストケース(Testcontainers + PostgreSQL)

| No | 状況 | 期待 |
|---|---|---|
| 1 | 商品を保存して取得 | 全項目一致 |
| 2 | sku 重複を保存 | 制約違反(DBが拒否) |
| 3 | stock.quantity = -1 を保存 | DBのCHECKが拒否 |
| 4 | 注文を保存 → 明細も保存(cascade) | 取得で明細が揃う |
| 5 | 改善前: 注文10件の一覧取得 | SQL発行 = 11回前後 |
| 6 | 改善後: 同じ取得 | SQL発行 = 1〜2回 |
| 7 | 空のDBに全マイグレーションを適用 | エラーなし |

### 完了条件
- [ ] H2 を使わず本物のPostgreSQLで通る
- [ ] N+1 の前後の SQL 回数が README に数値で載っている
- [ ] `git tag sys2-step2`

### 調べるキーワード
`Flyway migration` / `Testcontainers PostgreSQL @ServiceConnection` / `@OneToMany @ManyToOne LAZY` / `N+1 fetch join EntityGraph` / `Hibernate Statistics`

---

## Step 2-3: 注文ロジックと同時実行(約10時間)

### 注文API

| メソッド | パス | 概要 | 成功 | エラー |
|---|---|---|---|---|
| POST | /orders | 注文作成 | 201 | 400 / 404(商品なし) / 409(在庫不足) |
| GET | /orders/{id} | 取得 | 200 | 404 |
| POST | /orders/{id}/pay | 支払い済みにする | 200 | 409(不正遷移) |
| POST | /orders/{id}/ship | 発送 | 200 | 409 |
| POST | /orders/{id}/cancel | キャンセル | 200 | 409 |

### 注文の状態遷移

| 現在の状態 | pay | ship | cancel |
|---|---|---|---|
| CREATED | PAID | ✕ | CANCELLED(在庫戻す) |
| PAID | ✕ | SHIPPED | CANCELLED(在庫戻す) |
| SHIPPED | ✕ | ✕ | ✕ |
| CANCELLED | ✕ | ✕ | ✕ |

✕ は 409。表の全16セルをテストする。

### 業務ルール

| ルール | 内容 |
|---|---|
| 在庫引当 | 注文作成時に、明細の数量ぶん在庫を減らす |
| 全体ロールバック | 明細のどれか1つでも在庫不足なら、注文も在庫減少も無かったことになる |
| 数量 | 1〜99 |
| 同一商品の重複行 | 同じ商品が2行あれば合算 or 400(どちらか決める) |
| 金額 | 注文時の単価を明細に保存(後で商品価格が変わっても注文金額は変わらない) |

### 同時実行の2方式(両方実装して比較)

| 方式 | 概要 | 調べる点 |
|---|---|---|
| 楽観ロック | version 列で更新時に衝突を検知し、衝突時はやり直し(または409) | 衝突が多いと再試行が増える |
| 悲観ロック | 在庫行を `SELECT ... FOR UPDATE` で先に確保 | 待ち行列ができる・デッドロック |

→ README に比較表(実装の複雑さ / 衝突が多いときの挙動 / 採用理由)を作る。

### テストケース

| No | 状況 | 期待 |
|---|---|---|
| 1 | 在庫10、50スレッドが同時に1個ずつ注文 | **成功ちょうど10件・失敗40件・在庫0・マイナスなし** |
| 2 | 1を10回連続で実行 | 毎回同じ結果 |
| 3 | 2商品の注文で、2つ目が在庫不足 | 1つ目の在庫も減っていない、注文も無い |
| 4 | 注文作成の途中で例外(わざと) | ロールバックされる |
| 5 | 状態遷移の全16セル | 表の通り |
| 6 | キャンセルで在庫が戻る | 元の数に戻る |
| 7 | キャンセルを2回同時に呼ぶ | 在庫が二重に戻らない |
| 8 | 商品価格を後から変更 | 既存注文の金額は不変 |

### 完了条件
- [ ] No.1 が10回連続で緑(フラキーでない)
- [ ] 楽観/悲観の比較表が README にある
- [ ] `git tag sys2-step3`

### 調べるキーワード
`@Transactional 伝播 ロールバック条件` / `@Version OptimisticLockException` / `@Lock PESSIMISTIC_WRITE` / `ExecutorService CountDownLatch` / `トランザクション分離レベル`

---

## Step 2-4: 認証認可(約6時間)

### API

| メソッド | パス | 権限 | 概要 |
|---|---|---|---|
| POST | /auth/register | 誰でも | ユーザー登録(パスワードはBCrypt保存) |
| POST | /auth/login | 誰でも | JWT発行 |
| POST/PUT/DELETE | /products... | ADMIN | 商品管理 |
| GET | /products... | 誰でも | 参照 |
| POST | /orders | USER | 注文 |
| GET | /orders/{id} | 本人 or ADMIN | 参照 |
| POST | /orders/{id}/cancel | 本人 or ADMIN | キャンセル |

### JWT の仕様

| 項目 | 内容 |
|---|---|
| 有効期限 | 30分 |
| クレーム | ユーザーID、ロール |
| 署名鍵 | 環境変数から読む(コードに直書きしない) |
| 失効 | 今回は期限切れのみ(ログアウト時の無効化は扱わない旨を README に) |

### テストケース

| No | 状況 | 期待 |
|---|---|---|
| 1 | トークンなしで POST /orders | 401 |
| 2 | USER で POST /products | 403 |
| 3 | ADMIN で POST /products | 201 |
| 4 | 他人の注文を GET | 404 か 403(どちらか決めて統一) |
| 5 | 期限切れトークン | 401 |
| 6 | 署名を改ざんしたトークン | 401 |
| 7 | 登録後のDBを見て、パスワード列が平文でない | BCryptハッシュ |
| 8 | 同じユーザー名で登録 | 409 |
| 9 | ログイン失敗(誤パスワード) | 401。ユーザー存在の有無を漏らさない |

### 完了条件
- [ ] 秘密鍵・DBパスワードが Git 履歴に含まれていない
- [ ] 認可漏れ(他人の注文を触れる)が全エンドポイントでテスト済み
- [ ] `git tag sys2-step4`

### 調べるキーワード
`Spring Security SecurityFilterChain` / `BCryptPasswordEncoder` / `JWT jjwt または nimbus` / `@PreAuthorize` / `IDOR`

---

## Step 2-5: 結合テストと仕上げ(約4時間)

### E2E シナリオ(1本)

| 順 | 操作 | 確認 |
|---|---|---|
| 1 | ユーザー登録 → ログイン | トークン取得 |
| 2 | ADMIN が商品登録・在庫設定 | 201 |
| 3 | USER が注文 | 201、在庫が減る |
| 4 | 注文を支払い | PAID |
| 5 | キャンセル | CANCELLED、在庫が戻る |
| 6 | もう一度キャンセル | 409 |

### Docker

| ファイル | 内容 |
|---|---|
| Dockerfile | APIをビルドして実行するイメージ |
| compose.yaml | api + postgres。DBが先に起動してからapiが起動 |

### 完了条件
- [ ] `docker compose up` 一発で起動し、`/actuator/health` が `UP`
- [ ] E2Eが緑
- [ ] `git tag sys2-step5`

### 調べるキーワード
`SpringBootTest webEnvironment RANDOM_PORT` / `Dockerfile multi-stage` / `docker compose depends_on healthcheck` / `Spring Boot Actuator`
