package rollinghash;

/**
 * Rolling hash by cyclic polynomials, also known as Buzhash.
 *
 * <p>To get strongly universal hash values, ignore the first or last {@code n-1} bits of the
 * result, where {@code n} is the window length.
 *
 * <p>Hash values are only comparable within a single run of the JVM. Instances are not thread-safe.
 */
public class CyclicHash {

    /** Number of bits in a hash value, and the maximal window length. */
    public static final int wordsize = Integer.SIZE;

    private static final CharacterHash HASHER = CharacterHash.getInstance();

    /** The current hash value. */
    public int hashvalue;

    private final int n;

    /**
     * Creates a hasher for windows of {@code n} characters.
     *
     * @param n the window length, between 1 and {@link #wordsize}
     * @throws IllegalArgumentException if {@code n} is out of range
     */
    public CyclicHash(int n) {
        if (n < 1 || n > wordsize) {
            throw new IllegalArgumentException(
                    "window length must be between 1 and " + wordsize + ": " + n);
        }
        this.n = n;
    }

    /**
     * Appends a character without removing one. Call this for the first {@code n} characters.
     *
     * @param c the character to add
     * @return the updated hash value
     */
    public int eat(char c) {
        hashvalue = Integer.rotateLeft(hashvalue, 1) ^ HASHER.hashvalues[c];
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
        hashvalue =
                Integer.rotateLeft(hashvalue, 1)
                        ^ Integer.rotateLeft(HASHER.hashvalues[outchar], n)
                        ^ HASHER.hashvalues[inchar];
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
            value = Integer.rotateLeft(value, 1) ^ HASHER.hashvalues[s.charAt(i)];
        }
        return value;
    }
}
