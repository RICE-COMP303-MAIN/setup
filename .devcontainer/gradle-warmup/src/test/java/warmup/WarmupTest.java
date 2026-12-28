package warmup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/** Something to test. */
class WarmupTest {
    @Test
    void one() {
        assertEquals(1, Warmup.one());
    }

    @ParameterizedTest
    @ValueSource(ints = {1})
    void oneAgain(int expected) {
        assertEquals(expected, Warmup.one());
    }
}
