
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class Library extends LibraryOperations {

    // Collections
    private ArrayList<Book> books = new ArrayList<>();

    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIDs = new HashSet<>();

    private int nextMemberID = 1001;
    private int nextIssueID = 1;

    // 1. Add Book
    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    // 2. Display All Books
    @Override
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        for (Book book : books) {
            System.out.println("--------------------");
            book.displayBookDetails();
        }

        System.out.println("--------------------");
        System.out.println("Total Books: " + books.size());
    }

    // 3. Search Book
    public void searchBook(int bookId) {

        Book book = bookMap.get(bookId);

        if (book != null) {
            book.displayBookDetails();
        } else {
            System.out.println("Book Not Found!");
        }
    }

    // 4. Register Student
    public void registerStudent(String name, long contact,
                                String department, int year) {

        Student student = new Student(
                nextMemberID++, name, contact, department, year);

        members.add(student);

        System.out.println("Student Registered Successfully!");
        System.out.println("Member ID: " + student.getMemberID());
    }

    // 5. Register Faculty
    public void registerFaculty(String name, long contact,
                                String department, String designation) {

        Faculty faculty = new Faculty(
                nextMemberID++, name, contact, department, designation);

        members.add(faculty);

        System.out.println("Faculty Registered Successfully!");
        System.out.println("Member ID: " + faculty.getMemberID());
    }

    // 6. Display All Members
    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Registered!");
            return;
        }

        for (LibraryMember member : members) {

            System.out.println("--------------------");

            member.displayMemberDetails();
        }
    }

    // 7. Search Member
    public LibraryMember searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberID() == memberId) {
                return member;
            }
        }

        return null;
    }

    public void findMember(int memberId) {

        LibraryMember member = searchMember(memberId);

        if (member != null) {
            member.displayMemberDetails();
        } else {
            System.out.println("Member Not Found!");
        }
    }

    // 8. Issue Book
    @Override
    public void issueBook(int bookId, int memberId) {

        LibraryMember member = searchMember(memberId);

        Book book = bookMap.get(bookId);

        if (member == null) {
            System.out.println("Member Not Found!");
            return;
        }

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                nextIssueID++, memberId, bookId);

        issueRecords.put(record.getIssueID(), record);

        issuedBookIDs.add(bookId);

        System.out.println("Book Issued Successfully!");

        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());

        System.out.println("Available Copies: " +
                book.getAvailableCopies());
    }

    // 9. Return Book
    @Override
    public void returnBook(int bookId, int memberId) {

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookID() == bookId &&
                record.getMemberID() == memberId &&
                record.isActive()) {

                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No Active Issue Record Found!");
            return;
        }

        activeRecord.setActive(false);

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        // Check whether the same book has other active issues
        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookID() == bookId &&
                record.isActive()) {

                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIDs.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
        System.out.println("Book Name: " + book.getBookName());

        System.out.println("Available Copies: " +
                book.getAvailableCopies());
    }

    // 10. Display Issued Books
    public void displayIssuedBooks(boolean activeOnly) {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Found!");
            return;
        }

        for (IssueRecord record : issueRecords.values()) {

            if (activeOnly && !record.isActive()) {
                continue;
            }

            Book book = bookMap.get(record.getBookID());

            System.out.println("--------------------");

            record.displayIssueDetails();

            if (book != null) {
                System.out.println("Book Name: " +
                        book.getBookName());
            }
        }
    }

    // 11. Generate Library Report
    public void generateReport() {

        int totalCopies = 0;
        int activeIssues = 0;
        int unavailableBooks = 0;

        for (Book book : books) {

            totalCopies += book.getAvailableCopies();

            if (book.getAvailableCopies() == 0) {
                unavailableBooks++;
            }
        }

        for (IssueRecord record : issueRecords.values()) {

            if (record.isActive()) {
                activeIssues++;
            }
        }

        System.out.println("\n===== LIBRARY REPORT =====");

        System.out.println("Total Books Registered: " +
                books.size());

        System.out.println("Total Registered Members: " +
                members.size());

        System.out.println("Total Active Issue Records: " +
                activeIssues);

        System.out.println("Total Available Copies: " +
                totalCopies);

        System.out.println("Unavailable Books: " +
                unavailableBooks);

        System.out.println("Unique Issued Book IDs: " +
                issuedBookIDs.size());
    }
}
