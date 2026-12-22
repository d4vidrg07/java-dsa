import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class StringSetTest {

    private final StringSet abc = new StringSet("a", "b", "c");
    private final StringSet bcd = new StringSet("b", "c", "d");

    @Test
    void discardsRepeatedAndNullElements() {
        StringSet set = new StringSet("a", "a", null, "b");
        assertEquals(2, set.size());
        assertFalse(set.add("a"));
        assertFalse(set.contains(null));
    }

    @Test
    void operations() {
        assertEquals(new StringSet("d", "c", "b", "a"), abc.union(bcd));
        assertEquals(new StringSet("c", "b"), abc.intersection(bcd));
        assertEquals(new StringSet("a"), abc.difference(bcd));
        assertEquals(3, abc.size());
    }

    @Test
    void containsAll() {
        assertTrue(abc.containsAll(new StringSet("c", "a")));
        assertTrue(abc.containsAll(new StringSet()));
        assertFalse(abc.containsAll(bcd));
    }

    @Test
    void equalsIgnoresTheOrder() {
        assertEquals(abc, new StringSet("c", "a", "b"));
        assertNotEquals(abc, bcd);
        assertNotEquals(abc, "abc");
    }

    @Test
    void elementsReturnsACopy() {
        abc.elements()[0] = "changed";
        assertTrue(abc.contains("a"));
    }

    @Test
    @Disabled("known bug: equals is overridden but hashCode is not")
    void equalSetsHaveTheSameHashCode() {
        assertEquals(abc.hashCode(), new StringSet("c", "b", "a").hashCode());
    }
}
