package librarymanagement;

import java.io.*;
import java.util.ArrayList;

public class FileManager {

    private static final String FILE_NAME = "data.txt";

    public void saveBooks(ArrayList<Book> books) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Book book : books) {

                writer.println(book.getBookId() + "," +
                        book.getBookName() + "," +
                        book.getAuthor() + "," +
                        book.getCategory() + "," +
                        book.isAvailable());

            }

            System.out.println("Books saved successfully.");

        } catch (IOException e) {
            System.out.println("Error while saving data.");
        }

    }

    public ArrayList<Book> loadBooks() {

        ArrayList<Book> books = new ArrayList<>();

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return books;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                Book book = new Book(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3]
                );

                book.setAvailable(Boolean.parseBoolean(data[4]));

                books.add(book);
            }

        } catch (IOException e) {
            System.out.println("Error while loading data.");
        }

        return books;
    }
}