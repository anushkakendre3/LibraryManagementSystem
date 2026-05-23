class Book {

    int id;
    String title;
    String author;

    // Constructor
    Book(int id, String title, String author) {

        this.id = id;
        this.title = title;
        this.author = author;
    }

    // Display Book Details
    void displayBook() {

        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}