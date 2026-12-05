
import java.util.Scanner;

public class MergePro{

    // Node creation
    static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Two linked lists
    static Node head1, tail1;
    static Node head2, tail2;

    // Add to first linked list
    public static void addFirstList(int val) {
        Node newNode = new Node(val);

        if (head1 == null) {
            head1 = tail1 = newNode;
            return;
        }

        tail1.next = newNode;
        tail1 = newNode;
    }

    // Add to second linked list
    public static void addSecondList(int val) {
        Node newNode = new Node(val);

        if (head2 == null) {
            head2 = tail2 = newNode;
            return;
        }

        tail2.next = newNode;
        tail2 = newNode;
    }

    // Merge two sorted linked lists
    public static Node merge(Node list1, Node list2) {

        if (list1 == null || list2 == null) {
            return list1 == null ? list2 : list1;
        }

        if (list1.val <= list2.val) {
            list1.next = merge(list1.next, list2);
            return list1;
        } else {
            list2.next = merge(list1, list2.next);
            return list2;
        }
    }

    // Print linked list
    public static void print(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + "->");
            temp = temp.next;
        }

        System.out.println("null");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter size of List 1:");
        int n = sc.nextInt();

        System.out.println("Enter elements of List 1:");
        for (int i = 0; i < n; i++) {
            addFirstList(sc.nextInt());
        }

        System.out.println("Enter size of List 2:");
        int m = sc.nextInt();

        System.out.println("Enter elements of List 2:");
        for (int i = 0; i < m; i++) {
            addSecondList(sc.nextInt());
        }

        System.out.println("List 1:");
        print(head1);

        System.out.println("List 2:");
        print(head2);

        Node result = merge(head1, head2);

        System.out.println("Merged Linked List:");
        print(result);

        sc.close();
    }
}
