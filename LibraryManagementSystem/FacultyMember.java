package LibraryManagementSystem;

public class FacultyMember extends LibraryMember {
    private static final int BORROW_LIMIT = 10;

    public FacultyMember(int memberId, String memberName) {
        super(memberId, memberName, "Faculty");
    }

    @Override
    public int calculateBorrowLimit() {
        return BORROW_LIMIT;
    }
}
