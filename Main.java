
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Library library = new Library();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println("     LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Register Student");
            System.out.println("5. Register Faculty");
            System.out.println("6. Display All Members");
            System.out.println("7. Search Member");
            System.out.println("8. Issue Book");
            System.out.println("9. Return Book");
            System.out.println("10. Display Issued Books");
            System.out.println("11. Generate Library Report");
            System.out.println("12. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                // Add Book
                case 1:

                    System.out.print("Enter Book ID: ");
                    int bookId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String bookName = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Category: ");
                    String category = sc.nextLine();

                    System.out.print("Enter Available Copies: ");
                    int copies = sc.nextInt();

                    if (bookId <= 0 || copies < 0) {
                        System.out.println("Invalid Book ID or Copies!");
                        break;
                    }

                    Book book = new Book(
                            bookId, bookName, author,
                            category, copies);

                    library.addBook(book);

                    break;

                // Display All Books
                case 2:

                    library.displayBooks();

                    break;

                // Search Book
                case 3:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    library.searchBook(searchId);

                    break;

                // Register Student
                case 4:

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String studentName = sc.nextLine();

                    System.out.print("Enter Contact Number: ");
                    long studentContact = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Year: ");
                    int year = sc.nextInt();

                    library.registerStudent(
                            studentName, studentContact,
                            department, year);

                    break;

                // Register Faculty
                case 5:

                    sc.nextLine();

                    System.out.print("Enter Faculty Name: ");
                    String facultyName = sc.nextLine();

                    System.out.print("Enter Contact Number: ");
                    long facultyContact = sc.nextLong();

                    sc.nextLine();

                    System.out.print("Enter Department: ");
                    String facultyDepartment = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    library.registerFaculty(
                            facultyName, facultyContact,
                            facultyDepartment, designation);

                    break;

                // Display All Members
                case 6:

                    library.displayMembers();

                    break;

                // Search Member
                case 7:

                    System.out.print("Enter Member ID: ");
                    int memberId = sc.nextInt();

                    library.findMember(memberId);

                    break;

                // Issue Book
                case 8:

                    System.out.print("Enter Member ID: ");
                    int issueMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int issueBookId = sc.nextInt();

                    library.issueBook(
                            issueBookId, issueMemberId);

                    break;

                // Return Book
                case 9:

                    System.out.print("Enter Member ID: ");
                    int returnMemberId = sc.nextInt();

                    System.out.print("Enter Book ID: ");
                    int returnBookId = sc.nextInt();

                    library.returnBook(
                            returnBookId, returnMemberId);

                    break;

                // Display Issued Books
                case 10:

                    System.out.println("1. Display All Issue Records");
                    System.out.println("2. Display Active Issues Only");

                    System.out.print("Enter Option: ");

                    int option = sc.nextInt();

                    if (option == 1) {

                        library.displayIssuedBooks(false);

                    } else if (option == 2) {

                        library.displayIssuedBooks(true);

                    } else {

                        System.out.println("Invalid Option!");
                    }

                    break;

                // Generate Library Report
                case 11:

                    library.generateReport();

                    break;

                // Exit
                case 12:

                    System.out.println("Thank You!");
                    System.out.println("Exiting Library System...");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 12);

        sc.close();
    }
}
