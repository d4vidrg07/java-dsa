public class InterestGroup extends ContainerBase {

    public InterestGroup() {
        super();
    }

    public boolean isMember(String member) {
        Node node = first;
        while (node != null) {
            if (node.value.equals(member)) {
                return true;
            }
            node = node.next;
        }
        return false;
    }

    public boolean addMember(String member) {
        if (isMember(member)) return false;

        Node newNode = new Node(member);
        if (first == null) {
            first = newNode;
            return true;
        }
        Node node = first;
        while (node.next != null) {
            node = node.next;
        }
        node.next = newNode;
        return true;
    }

    public int getSize() {
        int size = 0;
        Node node = first;
        while (node != null) {
            size++;
            node = node.next;
        }
        return size;
    }

    public InterestGroup union(InterestGroup other) {
        InterestGroup merged = new InterestGroup();

        Node node = first;
        while (node != null) {
            merged.addMember(node.value);
            node = node.next;
        }

        if (other.first != null) {
            Node otherNode = other.first;
            while (otherNode != null) {
                merged.addMember(otherNode.value);
                otherNode = otherNode.next;
            }
        }
        return merged;
    }

    public boolean removeMember(String member) {
        if (first == null) return false;

        // special case: the member is the first one
        if (first.value.equals(member)) {
            first = first.next;
            return true;
        }

        Node node = first;
        while (node.next != null) {
            if (node.next.value.equals(member)) {
                node.next = node.next.next;
                return true;
            }
            node = node.next;
        }
        return false;
    }
}
