import java.util.HashSet;
import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        //task9
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        HashSet<String> uniqueWords = new HashSet<>();
        for (String word : words) {
            uniqueWords.add(word);
        }

        System.out.println("Unique words: " + uniqueWords);
    }
}

