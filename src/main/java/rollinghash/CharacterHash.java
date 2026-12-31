package rollinghash;

import java.util.Random;

/**
 * Table mapping each {@code char} to a random 32-bit value.
 *
 * <p>Not meant to be used directly: see {@link CyclicHash} and {@link RabinKarpHash} instead.
 */
public class CharacterHash {

    private static final CharacterHash INSTANCE = new CharacterHash();

    /** Random hash values, indexed by character. */
    public final int[] hashvalues = new Random().ints(1 << Character.SIZE).toArray();

    /** Creates a table filled with fresh random values. */
    public CharacterHash() {}

    /**
     * Returns the table shared by all hashers in this JVM. Its values differ from one run to the
     * next.
     *
     * @return the shared table
     */
    public static CharacterHash getInstance() {
        return INSTANCE;
    }
}
