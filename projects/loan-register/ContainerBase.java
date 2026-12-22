/** Minimal stand-in for the base class that the course provides: a singly linked list of loans. */
public class ContainerBase {

    protected static class Node {
        Loan value;
        Node next;

        Node(Loan value) {
            this.value = value;
        }
    }

    protected Node first;
    protected Node last;
}
