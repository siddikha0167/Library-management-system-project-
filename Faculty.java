public class Faculty extends LibraryMember{
    String department;
    String designation;
    Faculty(int memberID, String memberName, long contactNumber,
            String department, String designation) {

        super(memberID, memberName, contactNumber);

        this.department = department;
        this.designation = designation;
    }
    @Override 
    public void displayMemberDetails(){
        super.displayMemberDetails();
        System.out.println("Department: " + department);
        System.out.println("Year: " + designation);
    }
}
