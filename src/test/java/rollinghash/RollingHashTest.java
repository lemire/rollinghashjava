package rollinghash;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class RollingHashTest {

    private static final String TEXT = randomText(100_000);

    private static String randomText(int length) {
        Random random = new Random(1234);
        StringBuilder sb = new StringBuilder(length);
        for (int k = 0; k < length; ++k) {
            sb.append((char) random.nextInt());
        }
        return sb.toString();
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6, 7, 8, 9, 31, 32})
    void cyclicMatchesNonRolling(int n) {
        CyclicHash hasher = new CyclicHash(n);
        for (int k = 0; k < n; ++k) {
            hasher.eat(TEXT.charAt(k));
        }
        assertEquals(CyclicHash.nonRollingHash(TEXT.substring(0, n)), hasher.hashvalue);
        for (int k = n; k < TEXT.length(); ++k) {
            int rolling = hasher.update(TEXT.charAt(k - n), TEXT.charAt(k));
            assertEquals(CyclicHash.nonRollingHash(TEXT.substring(k - n + 1, k + 1)), rolling);
        }
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 6, 7, 8, 9, 32, 100})
    void rabinKarpMatchesNonRolling(int n) {
        RabinKarpHash hasher = new RabinKarpHash(n);
        for (int k = 0; k < n; ++k) {
            hasher.eat(TEXT.charAt(k));
        }
        assertEquals(RabinKarpHash.nonRollingHash(TEXT.substring(0, n)), hasher.hashvalue);
        for (int k = n; k < TEXT.length(); ++k) {
            int rolling = hasher.update(TEXT.charAt(k - n), TEXT.charAt(k));
            assertEquals(RabinKarpHash.nonRollingHash(TEXT.substring(k - n + 1, k + 1)), rolling);
        }
    }

    @Test
    void rejectsInvalidWindowLengths() {
        assertThrows(IllegalArgumentException.class, () -> new CyclicHash(0));
        assertThrows(IllegalArgumentException.class, () -> new CyclicHash(33));
        assertThrows(IllegalArgumentException.class, () -> new RabinKarpHash(0));
    }
}
