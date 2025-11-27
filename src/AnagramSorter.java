import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class AnagramSorter {
    public static void main(String[] args) throws Exception {
        ArrayList<Word> words = new ArrayList<Word>();
        try {
            File file = new File("res/sample.txt");
            Scanner in = new Scanner(file);
            while (in.hasNextLine()) {
                Word word = new Word(in.nextLine());
                words.add(word);
            }
            in.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
        words.sort((w1, w2) -> w1.isAnagram(w2));
        for (int i = 0; i < words.size(); i++) {
            Word word = words.get(i);
            System.out.print(word);
            if (i < words.size() - 1) {
                Word nextWord = words.get(i + 1);
                if (word.isAnagram(nextWord) == 0) {
                    System.out.print(" ");
                } else {
                    System.out.println();
                }
            }
        }
    }
}
