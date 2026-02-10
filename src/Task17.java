import java.util.ArrayDeque;

public class Task17 {
    public static void main(String[] args) {

        ArrayDeque<String> deque = new ArrayDeque<>();

        deque.add("a");
        deque.add("b");
        deque.add("c");
        deque.add("b");
        deque.add("a");

        System.out.println("Original deque: " + deque);

        deque.removeFirstOccurrence("b");
        System.out.println("After removeFirstOccurrence(b): " + deque);

        deque.removeLastOccurrence("a");
        System.out.println("After removeLastOccurrence(a): " + deque);
    }
}
