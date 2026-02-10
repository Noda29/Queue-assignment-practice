import java.util.ArrayDeque;

public class Task13 {
    public static void main(String[] args) {
        //task12
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.addFirst(10);
        deque.addFirst(20);

        deque.addLast(30);
        deque.addLast(40);

        System.out.println("Elements in deque:");
        for (Integer num : deque) {
            System.out.println(num);
        }
    }
}

