import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class SmokeTest{

    @Test
    public void assertThatTest() {
        String goodMorning = "おはよう";
        assertThat(goodMorning).isEmpty();
    }
}
