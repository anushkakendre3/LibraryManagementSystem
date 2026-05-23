import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        // File Handler Object
        FileHandler fileHandler = new FileHandler();

        // Load books automatically
        fileHandler.loadBooks(library);

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");

            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Calculate Fine");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    Book book = new Book(id, title, author);

                    library.addBook(book);

                    break;

                case 2:

                    library.viewBooks();

                    break;

                case 3:

                    System.out.print("Enter book title to search: ");

                    String searchTitle = sc.nextLine();

                    library.searchBook(searchTitle);

                    break;

                case 4:

                    System.out.print("Enter book title to remove: ");

                    String removeTitle = sc.nextLine();

                    library.removeBook(removeTitle);

                    break;

                case 5:

                    System.out.print("Enter book title to issue: ");

                    String issueTitle = sc.nextLine();

                    System.out.print("Enter Student ID: ");

                    int studentId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");

                    String studentName = sc.nextLine();

                    System.out.print("Enter Due Days: ");

                    int dueDays = sc.nextInt();

                    sc.nextLine();

                    Student student =
                            new Student(studentId, studentName);

                    library.issueBook(
                            issueTitle,
                            student,
                            dueDays
                    );

                    break;

                case 6:

                    System.out.print("Enter book title to return: ");

                    String returnTitle = sc.nextLine();

                    library.returnBook(returnTitle);

                    break;

                case 7:

                    System.out.print("Enter late days: ");

                    int lateDays = sc.nextInt();

                    sc.nextLine();

                    library.calculateFine(lateDays);

                    break;

                case 8:

                    // Save books before exit
                    fileHandler.saveBooks(library);

                    System.out.println("Exiting Program...");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}