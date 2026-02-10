import java.util.HashSet;

public class Task4 {
    public static void main(String[] args) {
        //task4
        HashSet<String> names = new HashSet<>();

        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");
        names.add("Diana");
        names.add("Eve");

        boolean removed = names.remove("Charlie");

        System.out.println(removed);
        System.out.println(names);
    }
}

