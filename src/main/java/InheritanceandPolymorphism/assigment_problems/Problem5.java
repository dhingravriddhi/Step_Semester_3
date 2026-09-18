package main.java.InheritanceandPolymorphism.assigment_problems;
class GymMember {
    private int monthlyFee;
    private int feesPaid;
    private static int membersEnrolled = 0;
    private final String membershipNumber;
    public GymMember(int monthlyFee) {
        this.monthlyFee = monthlyFee;
        this.feesPaid = 0;
        membersEnrolled++;
        membershipNumber =
                "GYM-" + (2000 + membersEnrolled);
    }
    public void payFee(int amount) {
        feesPaid += amount;
    }
    public void payFee(int amount, String mode) {
        System.out.println("Payment mode: " + mode);
        payFee(amount);
    }
    public int getFeesPaid() {
        return feesPaid;
    }
    public static boolean isValidReferralCode(String code) {
        if (code == null || code.length() != 4) {
            return false;
        }
        if (code.charAt(0) != 'G') {
            return false;
        }
        if (!Character.isDigit(code.charAt(1))) {
            return false;
        }
        if (!Character.isDigit(code.charAt(2))) {
            return false;
        }
        if (!Character.isUpperCase(code.charAt(3))) {
            return false;
        }
        return true;
    }
    public static int getMembersEnrolled() {
        return membersEnrolled;
    }
    public String getMembershipNumber() {
        return membershipNumber;
    }
}
class GroupClassMember extends GymMember {
    private String className;
    public GroupClassMember(int monthlyFee, String className) {
        super(monthlyFee);
        this.className = className;
    }
}
public class Problem5 {
    static String processWeeklyCheckIn(GymMember[] members) {
        int processed = 0;
        int nullSkipped = 0;
        int group = 0;
        int individual = 0;
        for (GymMember member : members) {
            if (member == null) {
                nullSkipped++;
                continue;
            }
            processed++;
            if (member instanceof GroupClassMember) {
                group++;
            } else {
                individual++;
            }
        }
        return processed
                + " processed | "
                + nullSkipped
                + " null skipped | "
                + group
                + " group | "
                + individual
                + " individual";
    }
    public static void main(String[] args) {
        GymMember member1 =
                new GymMember(1000);
        GroupClassMember member2 =
                new GroupClassMember(1500, "Zumba");
        System.out.println(
                "Membership Number: "
                + member1.getMembershipNumber()
        );
        System.out.println(
                "Members Enrolled: "
                + GymMember.getMembersEnrolled()
        );
        member1.payFee(500);
        member2.payFee(1000, "UPI");
        System.out.println(
                "Member 1 Fees Paid: "
                + member1.getFeesPaid()
        );
        System.out.println(
                "Member 2 Fees Paid: "
                + member2.getFeesPaid()
        );
        System.out.println(
                "G45B: "
                + GymMember.isValidReferralCode("G45B")
        );
        System.out.println(
                "G4B: "
                + GymMember.isValidReferralCode("G4B")
        );
        System.out.println(
                "X45B: "
                + GymMember.isValidReferralCode("X45B")
        );
        GymMember[] members = {
                new GroupClassMember(1500, "Zumba"),
                null,
                new GymMember(1000)
        };
        System.out.println(
                processWeeklyCheckIn(members)
        );
    }
}