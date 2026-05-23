class Book {

    int id;
    String title;
    String author;

    boolean isIssued;

    // Student who borrowed the book
    Student issuedTo;

    // Due days
    int dueDays;

    // Constructor
    Book(int id, String title, String author) {

        this.id = id;
        this.title = title;
        this.author = author;

        this.isIssued = false;

        this.issuedTo = null;

        this.dueDays = 0;
    }

    // Display Book Details
    void displayBook() {

        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Issued: " + isIssued);

        if (issuedTo != null) {

            System.out.println("Issued To: " + issuedTo.studentName);

            System.out.println("Due Days: " + dueDays);
        }
    }
}