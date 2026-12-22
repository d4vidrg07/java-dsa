/** Minimal stand-in for the base class that the course provides: a singly linked list of tasks. */
public class BaseContainer {

    protected static class Node {
        Task value;
        Node next;

        Node(Task value) {
            this.value = value;
        }
    }

    protected Node first;
    protected Node last;
}
