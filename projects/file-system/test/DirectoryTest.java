import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DirectoryTest {

    private final Directory root = new Directory("root", "admin");
    private final Directory sub = new Directory("sub", "admin");

    @Test
    void rejectsInvalidNodes() {
        File file = new File("a.txt", "ana");
        assertTrue(root.addNode(file));
        assertFalse(root.addNode(file));
        assertFalse(root.addNode(null));
        assertFalse(root.addNode(new File(".", "ana")));
        assertFalse(root.addNode(new File("..", "ana")));
    }

    @Test
    void sizeIsRecursive() {
        root.addNode(new File("a.txt", "ana"));
        root.addNode(sub);
        sub.addNode(new File("b.txt", "ana"));
        assertEquals(4 + 10 + 4 + 10, root.getSize());
    }

    @Test
    void ownerSearchLooksAtFilesInsideSubdirectories() {
        root.addNode(sub);
        sub.addNode(new File("b.txt", "mark"));
        assertTrue(root.hasOwnerFiles("mark"));
        assertFalse(root.hasOwnerFiles("admin"));       // only owns directories
    }

    @Test
    void sortsByOwnerAndName() {
        root.addNode(new File("c", "luis"));
        root.addNode(new File("b", "ana"));
        root.addNode(new File("a", "luis"));
        assertEquals("[file:[ana] - b, file:[luis] - a, file:[luis] - c]",
                root.getNodesByOwnerAndName().toString());
    }
}
