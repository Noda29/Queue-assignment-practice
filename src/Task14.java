import java.util.ArrayDeque;

public class Task14 {
    public static void main(String[] args) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();

        boolean res1 = deque.offerFirst(10);
        boolean res2 = deque.offerFirst(20);
        boolean res3 = deque.offerLast(30);
        boolean res4 = deque.offerLast(40);

        System.out.println("offerFirst(10): " + res1);
        System.out.println("offerFirst(20): " + res2);
        System.out.println("offerLast(30): " + res3);
        System.out.println("offerLast(40): " + res4);

        System.out.println("Deque elements: " + deque);
    }
}

