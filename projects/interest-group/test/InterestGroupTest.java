import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class InterestGroupTest {

    private static InterestGroup groupOf(String... members) {
        InterestGroup group = new InterestGroup();
        for (String member : members) {
            group.addMember(member);
        }
        return group;
    }

    @Test
    void doesNotAcceptRepeatedMembers() {
        InterestGroup group = groupOf("ana", "luis");
        assertFalse(group.addMember("ana"));
        assertEquals(2, group.getSize());
    }

    @Test
    void removesFirstMiddleAndLast() {
        InterestGroup group = groupOf("a", "b", "c", "d");
        assertTrue(group.removeMember("a"));
        assertTrue(group.removeMember("c"));
        assertTrue(group.removeMember("d"));
        assertFalse(group.removeMember("z"));
        assertTrue(group.isMember("b"));
        assertEquals(1, group.getSize());
    }

    @Test
    void removingFromAnEmptyGroup() {
        assertFalse(new InterestGroup().removeMember("a"));
    }

    @Test
    void unionHasNoDuplicatesAndKeepsTheOriginals() {
        InterestGroup first = groupOf("a", "b");
        InterestGroup second = groupOf("b", "c");
        InterestGroup union = first.union(second);
        assertEquals(3, union.getSize());
        assertTrue(union.isMember("a") && union.isMember("b") && union.isMember("c"));
        assertEquals(2, first.getSize());
        assertEquals(2, second.getSize());
    }
}
