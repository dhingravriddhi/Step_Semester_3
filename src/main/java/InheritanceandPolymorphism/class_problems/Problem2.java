package main.java.InheritanceandPolymorphism.class_problems;
class LibraryMember {
    private String memberId;
    private int borrowLimit;
    private int booksBorrowed;
    public LibraryMember(String memberId, int borrowLimit) {
        if (memberId == null ||memberId.trim().isEmpty() ||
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
    public void displayInfo() {
        System.out.println(
                "General Member | Books Borrowed: "
                + booksBorrowed
        );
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
    public void displayInfo() {
        System.out.println(
                "Student Member | Course: "
                + course
                + " | Books Borrowed: "
                + getBooksBorrowed()
        );
    }
}
class HonorsStudentMember extends StudentMember {
    private int bonusLimit;
    public HonorsStudentMember(String memberId,
                               int borrowLimit,
                               String course,
                               int bonusLimit) {
        super(memberId, borrowLimit, course);
        this.bonusLimit = bonusLimit;
    }
    @Override
    public void displayInfo() {
        System.out.println(
                "Honors Student Member | Course: "
                + getCourse()
                + " | Bonus Limit: "
                + bonusLimit
                + " | Books Borrowed: "
                + getBooksBorrowed()
        );
    }
}
class FacultyMember extends LibraryMember {
    private String department;
    public FacultyMember(String memberId,
                         int borrowLimit,
                         String department) {
        super(memberId, borrowLimit);
        this.department = department;
    }
    @Override
    public void displayInfo() {
        System.out.println(
                "Faculty Member | Department: "
                + department
                + " | Books Borrowed: "
                + getBooksBorrowed()
        );
    }
}
public class Problem2 {
    static String classifyGeneration(LibraryMember member) {
        if (member instanceof HonorsStudentMember) {
            return "Multilevel descendant (3 generations deep)";
        } else if (member instanceof FacultyMember) {
            return "Hierarchical sibling (independent branch)";
        } else if (member instanceof StudentMember) {
            return "Second generation";
        } else {
            return "Base generation";
        }
    }
    static int getTotalBooksBorrowed(LibraryMember[] members) {
        int total = 0;
        for (LibraryMember member : members) {
            total += member.getBooksBorrowed();
        }
        return total;
    }
    public static void main(String[] args) {
        LibraryMember general =
                new LibraryMember("LIB1", 3);
        StudentMember student =
                new StudentMember("STU2", 3, "CSE");
        HonorsStudentMember honors =
                new HonorsStudentMember(
                        "STU3",
                        3,
                        "ECE",
                        2
                );
        FacultyMember faculty =
                new FacultyMember(
                        "FAC1",
                        5,
                        "Physics"
                );
        student.borrowBook();
        student.borrowBook();
        honors.borrowBook();
        faculty.borrowBook();
        faculty.borrowBook();
        faculty.borrowBook();
        general.displayInfo();
        student.displayInfo();
        honors.displayInfo();
        faculty.displayInfo();
        System.out.println(
                classifyGeneration(honors)
        );
        System.out.println(
                classifyGeneration(faculty)
        );
        LibraryMember[] members = {
                student,
                honors,
                faculty
        };
        System.out.println(
                "Total Books Borrowed: "
                + getTotalBooksBorrowed(members)
        );
    }
}