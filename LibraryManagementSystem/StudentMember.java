package LibraryManagementSystem;

public class StudentMember extends LibraryMember {
    private static final int BORROW_LIMIT = 3;

    public StudentMember(int memberId, String memberName) {
        super(memberId, memberName, "Student");
    }

    @Override
    public int calculateBorrowLimit() {
        return BORROW_LIMIT;
    }
}
