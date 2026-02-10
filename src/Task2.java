import java.util.HashSet;

public class Task2 {

    // task2
    public static boolean isAllowed(HashSet<String> allowedUsers, String name) {
        return allowedUsers.contains(name);
    }

    public static void main(String[] args) {

        HashSet<String> users = new HashSet<>();
        users.add("Alice");
        users.add("Bob");
        users.add("Charlie");

        System.out.println(isAllowed(users, "Alice"));
        System.out.println(isAllowed(users, "Eve"));

    }
}

