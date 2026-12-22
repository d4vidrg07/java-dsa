/** Minimal stand-in for the base class that the course provides: a singly linked list of member names. */
public class ContainerBase {

    protected static class Node {
        String value;
        Node next;

        Node(String value) {
            this.value = value;
        }
    }

    protected Node first;
    protected Node last;
}
