package rollinghash;

/**
 * Randomized Karp-Rabin rolling hash.
 *
 * <p>The 32-bit hash values are not universal; see {@link CyclicHash} for a stronger alternative.
 *
 * <p>Hash values are only comparable within a single run of the JVM. Instances are not thread-safe.
 */
public class RabinKarpHash {

    private static final int B = 31;

    private static final CharacterHash HASHER = CharacterHash.getInstance();

    /** The current hash value. */
    public int hashvalue;

    /** B to the power n, modulo 2^32. */
    private final int bToN;

    /**
     * Creates a hasher for windows of {@code n} characters.
     *
     * @param n the window length, at least 1
     * @throws IllegalArgumentException if {@code n} is less than 1
     */
    public RabinKarpHash(int n) {
        if (n < 1) {
            throw new IllegalArgumentException("window length must be at least 1: " + n);
        }
        int power = 1;
        for (int i = 0; i < n; ++i) {
            power *= B;
        }
        bToN = power;
    }

    /**
     * Appends a character without removing one. Call this for the first {@code n} characters.
     *
     * @param c the character to add
     * @return the updated hash value
     */
    public int eat(char c) {
        hashvalue = B * hashvalue + HASHER.hashvalues[c];
        return hashvalue;
    }

    /**
     * Slides the window by one character.
     *
     * @param outchar the character leaving the window
     * @param inchar the character entering the window
     * @return the updated hash value
     */
    public int update(char outchar, char inchar) {
        hashvalue = B * hashvalue + HASHER.hashvalues[inchar] - bToN * HASHER.hashvalues[outchar];
        return hashvalue;
    }

    /**
     * Hashes a whole sequence from scratch. This is purely for testing purposes.
     *
     * @param s the characters to hash
     * @return the hash value
     */
    public static int nonRollingHash(CharSequence s) {
        int value = 0;
        for (int i = 0; i < s.length(); ++i) {
            value = B * value + HASHER.hashvalues[s.charAt(i)];
        }
        return value;
    }
}
