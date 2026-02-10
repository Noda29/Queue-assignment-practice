import java.util.HashSet;

public class Task7 {
    public static void main(String[] args) {
        //task7
        HashSet<Integer> setX = new HashSet<>();
        setX.add(1);
        setX.add(2);
        setX.add(3);
        setX.add(4);

        HashSet<Integer> setY = new HashSet<>();
        setY.add(3);
        setY.add(4);
        setY.add(5);

        setX.retainAll(setY);

        System.out.println(setX);
    }
}

