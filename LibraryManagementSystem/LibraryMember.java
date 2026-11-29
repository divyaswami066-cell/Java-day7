package LibraryManagementSystem;

public abstract class LibraryMember {
    private final int memberId;
    private final String memberName;
    private final String memberType;

    protected LibraryMember(int memberId, String memberName, String memberType) {
        if (memberId <= 0) {
            throw new IllegalArgumentException("Member ID must be positive.");
        }
        if (memberName == null || memberName.trim().isEmpty()
                || memberName.length() > 100) {
            throw new IllegalArgumentException(
                    "Member name must contain 1 to 100 characters.");
        }
        this.memberId = memberId;
        this.memberName = memberName.trim();
        this.memberType = memberType;
    }

    public int getMemberId() {
        return memberId;
    }

    public String getMemberName() {
        return memberName;
    }

    public String getMemberType() {
        return memberType;
    }

    public abstract int calculateBorrowLimit();
}
