import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveBooks(ArrayList<Book> books) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("books.txt"))) {

            for (Book book : books) {
                bw.write(book.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving books.");
        }
    }
}