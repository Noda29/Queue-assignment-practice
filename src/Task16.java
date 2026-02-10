import java.util.ArrayDeque;

public class Task16 {
    public static void main(String[] args) {

        ArrayDeque<Integer> deque = new ArrayDeque<>();

        deque.add(10);
        deque.add(20);
        deque.add(30);
        deque.add(40);

        System.out.println("poll(): " + deque.poll());
        System.out.println("pollFirst(): " + deque.pollFirst());
        System.out.println("pollLast(): " + deque.pollLast());
        System.out.println("poll(): " + deque.poll());

        System.out.println("poll() on empty deque: " + deque.poll());
    }
}

