public class Main {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(1, "Java", "James");
        Book b2 = new Book(2, "Python", "Guido");

        library.addBook(b1);
        library.addBook(b2);
    }
}