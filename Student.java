
public class Student extends LibraryMember {

    private String department;
    private int year;

    public Student(int memberID, String memberName,
                   long contactNumber, String department, int year) {

        super(memberID, memberName, contactNumber);

        this.department = department;
        this.year = year;
    }

    @Override
    public void displayMemberDetails() {

        super.displayMemberDetails();

        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
        System.out.println("Member Type: Student");
    }
}
