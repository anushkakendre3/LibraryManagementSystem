import java.util.ArrayList;

class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    void addBook(Book book) {

        books.add(book);

        System.out.println("Book Added Successfully!");
    }

    // View All Books
    void viewBooks() {

        if (books.isEmpty()) {

            System.out.println("No books available.");

            return;
        }

        for (Book book : books) {

            book.displayBook();

            System.out.println("----------------");
        }
    }

    // Search Book
    void searchBook(String title) {

        boolean found = false;

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                System.out.println("Book Found!\n");

                book.displayBook();

                found = true;
            }
        }

        if (!found) {

            System.out.println("Book not found.");
        }
    }

    // Remove Book
    void removeBook(String title) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                books.remove(book);

                System.out.println("Book Removed Successfully!");

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Issue Book
    void issueBook(String title, Student student, int dueDays) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                if (!book.isIssued) {

                    book.isIssued = true;

                    book.issuedTo = student;

                    book.dueDays = dueDays;

                    System.out.println(
                            "Book Issued Successfully to "
                            + student.studentName
                    );

                } else {

                    System.out.println("Book already issued.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Return Book
    void returnBook(String title) {

        for (Book book : books) {

            if (book.title.equalsIgnoreCase(title)) {

                if (book.isIssued) {

                    book.isIssued = false;

                    book.issuedTo = null;

                    book.dueDays = 0;

                    System.out.println("Book Returned Successfully!");

                } else {

                    System.out.println("Book was not issued.");
                }

                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Calculate Fine
    void calculateFine(int lateDays) {

        int fine = lateDays * 10;

        System.out.println("Fine Amount: Rs." + fine);
    }
}