
public class IssueRecord {

    private int issueID;
    private int memberID;
    private int bookID;
    private boolean active;

    public IssueRecord(int issueID, int memberID, int bookID) {

        this.issueID = issueID;
        this.memberID = memberID;
        this.bookID = bookID;
        this.active = true;
    }

    public int getIssueID() {
        return issueID;
    }

    public int getMemberID() {
        return memberID;
    }

    public int getBookID() {
        return bookID;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void displayIssueDetails() {

        System.out.println("Issue ID: " + issueID);
        System.out.println("Member ID: " + memberID);
        System.out.println("Book ID: " + bookID);
        System.out.println("Status: " +
                (active ? "Active" : "Returned"));
    }
}
