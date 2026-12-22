/** Minimal stand-in for the base class that the course provides: a singly linked list of clients. */
public class ContainerBase {

    protected static class Node {
        Client value;
        Node next;

        Node(Client value) {
            this.value = value;
        }
    }

    protected Node first;
    protected Node last;
}
