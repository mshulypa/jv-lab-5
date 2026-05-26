import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {
            File file = new File("input.txt");

            Scanner scanner = new Scanner(file);

            StringBuilder text = new StringBuilder();

            // зчитування тексту з файлу
            while (scanner.hasNextLine()) {
                text.append(scanner.nextLine()).append(" ");
            }

            scanner.close();

            // розбиваємо текст на слова
            String[] words = text.toString().trim().split("\\s+");

            // міняємо місцями кожні два сусідніх слова
            for (int i = 0; i < words.length - 1; i += 2) {

                String temp = words[i];
                words[i] = words[i + 1];
                words[i + 1] = temp;
            }

            // вивід результату
            for (String word : words) {
                System.out.print(word + " ");
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не знайдено!");
        }
    }
}