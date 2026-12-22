/**
 * Minimal stand-in for the base class that the course provides: a doubly linked
 * list of URLs with a pointer to the current page.
 */
public class ContainerBase {

    protected static class Node {
        String url;
        Node prev;
        Node next;

        Node(String url) {
            this.url = url;
        }
    }

    protected Node first;
    protected Node current;
}
