import java.util.HashSet;
import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        //task10
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter words separated by spaces:");
        String line = sc.nextLine();

        String[] words = line.split(" ");

        HashSet<String> uniqueWords = new HashSet<>();
        for (String word : words) {
            uniqueWords.add(word.toLowerCase());
        }

        System.out.println("Unique words (case-insensitive): " + uniqueWords);
    }
}
