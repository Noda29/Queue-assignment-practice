import java.util.HashSet;
import java.util.Scanner;
// task1
public class Main {
    public static void main(String[] args){
        //1
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println(set);
    }
}
