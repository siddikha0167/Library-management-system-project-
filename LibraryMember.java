
public class LibraryMember {

    private int memberID;
    private String memberName;
    private long contactNumber;

    public LibraryMember(int memberID, String memberName,
                         long contactNumber) {

        this.memberID = memberID;
        this.memberName = memberName;
        this.contactNumber = contactNumber;
    }

    public int getMemberID() {
        return memberID;
    }

    public String getMemberName() {
        return memberName;
    }

    public long getContactNumber() {
        return contactNumber;
    }

    public void displayMemberDetails() {

        System.out.println("Member ID: " + memberID);
        System.out.println("Member Name: " + memberName);
        System.out.println("Contact Number: " + contactNumber);
    }
}
