import java.util.ArrayList;

class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book book) {

        books.add(book);

        System.out.println("Book Added Successfully!");
    }
}