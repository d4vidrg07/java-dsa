import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;

class GroupTest {

    private final Person ana = new Person("Ana", "111");
    private final Person luis = new Person("Luis", "222");
    private final Group friends = new Group("friends");
    private final Group everyone = new Group("everyone");

    @Test
    void membershipLooksInsideNestedGroups() {
        friends.add(ana);
        everyone.add(friends);
        assertTrue(everyone.isMember(ana.getId()));
        assertFalse(everyone.isMember(luis.getId()));
    }

    @Test
    void rejectsRepeatedMembersAndCycles() {
        friends.add(ana);
        everyone.add(friends);
        assertFalse(everyone.add(ana));
        assertFalse(everyone.add(everyone));
        assertFalse(friends.add(everyone));
        assertFalse(friends.add(null));
    }

    @Test
    void removesOnlyDirectMembers() {
        friends.add(ana);
        everyone.add(friends);
        assertFalse(everyone.remove(ana.getId()));
        assertTrue(friends.remove(ana.getId()));
        assertFalse(friends.remove(ana.getId()));
    }

    @Test
    void sendsTheMessageToEveryPerson() {
        friends.add(ana);
        everyone.add(friends);
        everyone.add(luis);
        PrintStream original = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
        try {
            everyone.sendSMS("hi");
        } finally {
            System.setOut(original);
        }
        String sent = out.toString();
        assertTrue(sent.contains("SMS to 111: hi"));
        assertTrue(sent.contains("SMS to 222: hi"));
        assertEquals(2, sent.lines().count());
    }
}
