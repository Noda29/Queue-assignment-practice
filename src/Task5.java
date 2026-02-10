import java.util.HashSet;

public class Task5 {
    public static void main(String[] args) {
        //task5
        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        HashSet<Integer> set2 = new HashSet<>();
        set2.add(3);
        set2.add(4);
        set2.add(5);

        set1.addAll(set2);

        System.out.println(set1);
    }
}
