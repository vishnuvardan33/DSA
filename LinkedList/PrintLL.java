
import java.util.LinkedList;

public class PrintLL {

    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        list.addFirst(0);
        list.addLast(6);
        list.add(2, 1);
        //list.remove(3);
        //list.removeFirst();
        //list.removeLast();
        list.set(2, 10);

        System.out.println("Linked List:");
        System.out.println(list);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i) + " ");
        }

        System.out.println("Linked List: sum of elements");
        int sum = 0;
        for (int a : list) {
            sum += a;
        }
        System.out.println("Linked List:" + sum);
    }
}
