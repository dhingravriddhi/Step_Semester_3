package main.java.InheritanceandPolymorphism.class_problems;
class LibraryMember {
    private String memberId;
    private int borrowLimit;
    private int booksBorrowed;
    public LibraryMember(String memberId, int borrowLimit) {
        if (memberId == null ||
                memberId.trim().isEmpty() ||
                memberId.length() < 4) {
            throw new IllegalArgumentException("Invalid member ID");
        }
        this.memberId = memberId;
        this.borrowLimit = borrowLimit;
        this.booksBorrowed = 0;
    }
    public void borrowBook() {
        booksBorrowed++;
    }
    public int getBooksBorrowed() {
        return booksBorrowed;
    }
    public String displayInfo() {
        return "General | Books: "
                + booksBorrowed;
    }
}
class StudentMember extends LibraryMember {
    private String course;
    public StudentMember(String memberId,
                         int borrowLimit,
                         String course) {
        super(memberId, borrowLimit);
        this.course = course;
    }
    public String getCourse() {
        return course;
    }
    @Override
    public String displayInfo() {
        return "Student | Course: "
                + course
                + " | Books: "
                + getBooksBorrowed();
    }
}
public class Problem4 {
    static String batchPrint(LibraryMember[] members) {
        StringBuilder sb = new StringBuilder();
        for (LibraryMember member : members) {
            sb.append(member.displayInfo());
            if (member instanceof StudentMember) {
                StudentMember student =
                        (StudentMember) member;
                sb.append(
                        " [Course via downcast: "
                        + student.getCourse()
                        + "]"
                );
            }
            sb.append(" | ");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        LibraryMember plain =
                new LibraryMember("LB5", 3);
        StudentMember student =
                new StudentMember(
                        "STU6",
                        3,
                        "ECE"
                );
        LibraryMember[] members = {
                plain,
                student
        };
        System.out.println(
                batchPrint(members)
        );
        try {
            StudentMember bad =
                    (StudentMember) plain;
        } catch (ClassCastException e) {
            System.out.println(
                    "ClassCastException: Invalid downcast"
            );
        }
    }
}