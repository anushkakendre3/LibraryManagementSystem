import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

import java.io.BufferedReader;
import java.io.FileReader;

class FileHandler {

    // Save books to file
    void saveBooks(Library library) {

        try {

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("books.txt")
            );

            for (Book book : library.books) {

                writer.write(
                        book.id + "," +
                        book.title + "," +
                        book.author + "," +
                        book.isIssued
                );

                writer.newLine();
            }

            writer.close();

            System.out.println("Books saved successfully!");

        } catch (IOException e) {

            System.out.println("Error saving books.");
        }
    }

    // Load books from file
    void loadBooks(Library library) {

        try {

            BufferedReader reader = new BufferedReader(
                    new FileReader("books.txt")
            );

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);

                String title = data[1];

                String author = data[2];

                boolean isIssued = Boolean.parseBoolean(data[3]);

                Book book = new Book(id, title, author);

                book.isIssued = isIssued;

                library.books.add(book);
            }

            reader.close();

            System.out.println("Books loaded successfully!");

        } catch (IOException e) {

            System.out.println("No previous book data found.");
        }
    }
}