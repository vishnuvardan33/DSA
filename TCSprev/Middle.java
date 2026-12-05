
public class Middle {

    // Node creation
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Head and Tail
    public static Node head;
    public static Node tail;

    // Add at beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    // Add at end
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    // Add at a specific index
    public void add(int idx, int data) {

        if (idx < 0) {
            System.out.println("Invalid index");
            return;
        }

        if (idx == 0) {
            addFirst(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;

        while (i < idx - 1 && temp != null) {
            temp = temp.next;
            i++;
        }

        if (temp == null) {
            System.out.println("Invalid index");
            return;
        }

        newNode.next = temp.next;
        temp.next = newNode;

        if (newNode.next == null) {
            tail = newNode;
        }
    }

    // Find middle of linked list
    public Node findMiddle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    // Reverse linked list
    public Node reverse(Node head) {

        Node prev = null;
        Node curr = head;

        while (curr != null) {

            Node next = curr.next;

            curr.next = prev;

            prev = curr;
            curr = next;
        }

        return prev;
    }

    // Print linked list
    public void print() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + "->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String args[]) {

        Middle ll = new Middle();

        ll.addFirst(2);
        ll.addFirst(1);

        ll.addLast(3);
        ll.addLast(4);

        System.out.println("Original Linked List:");
        ll.print();

        // Insert 5 at index 2
        ll.add(2, 5);

        System.out.println("After Adding Middle:");
        ll.print();

        // Find middle
        Node mid = ll.findMiddle(head);

        System.out.println("Middle: " + mid.data);

        // Reverse linked list
        head = ll.reverse(head);

        // Update tail after reversing
        tail = head;

        // Actually tail must point to the old head.
        // After reversing, the old head is now the last node.
        // We can update it by traversing the list.

        while (tail.next != null) {
            tail = tail.next;
        }

        System.out.println("After Reversing:");
        ll.print();
    }
}
