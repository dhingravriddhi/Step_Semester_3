package main.java.InheritanceandPolymorphism.assigment_problems;
class GymMember {

    private String memberId;
    private int monthlyFee;
    private int sessionsAttended;

    public GymMember(String memberId, int monthlyFee) {

        if (memberId == null ||
                memberId.trim().isEmpty() ||
                memberId.length() < 4) {

            throw new IllegalArgumentException("Invalid member ID");
        }

        this.memberId = memberId;
        this.monthlyFee = monthlyFee;
        this.sessionsAttended = 0;
    }

    public void attendSession() {
        sessionsAttended++;
    }

    public int getSessionsAttended() {
        return sessionsAttended;
    }

    public void displayInfo() {
        System.out.println("Standard Member");
    }
}


class PremiumMember extends GymMember {

    private String trainerName;

    public PremiumMember(String memberId, int monthlyFee, String trainerName) {

        super(memberId, monthlyFee);
        this.trainerName = trainerName;
    }

    public String getTrainerName() {
        return trainerName;
    }

    @Override
    public void displayInfo() {
        System.out.println("Premium Member | Trainer: " + trainerName);
    }
}


class EliteMember extends PremiumMember {

    private String lockerNumber;

    public EliteMember(String memberId, int monthlyFee,
                       String trainerName, String lockerNumber) {

        super(memberId, monthlyFee, trainerName);
        this.lockerNumber = lockerNumber;
    }

    @Override
    public void displayInfo() {
        System.out.println("Elite Member | Trainer: "
                + getTrainerName()
                + " | Locker: "
                + lockerNumber);
    }
}


class GroupClassMember extends GymMember {

    private String className;

    public GroupClassMember(String memberId, int monthlyFee,
                            String className) {

        super(memberId, monthlyFee);
        this.className = className;
    }

    @Override
    public void displayInfo() {
        System.out.println("Group Class Member | Class: " + className);
    }
}


public class Problem2 {

    static String classifyGeneration(GymMember member) {

        if (member instanceof EliteMember) {
            return "Multilevel descendant (3 generations deep)";
        }

        if (member instanceof GroupClassMember) {
            return "Hierarchical sibling (independent branch)";
        }

        if (member instanceof PremiumMember) {
            return "Second generation";
        }

        return "Base generation";
    }


    static int getTotalSessionsAttended(GymMember[] members) {

        int total = 0;

        for (GymMember member : members) {
            total += member.getSessionsAttended();
        }

        return total;
    }


    public static void main(String[] args) {

        GymMember normal =
                new GymMember("MEM1", 1000);

        PremiumMember premium =
                new PremiumMember("MEM2", 1500, "Coach Riya");

        EliteMember elite =
                new EliteMember("MEM3", 2500, "Coach Arjun", "L-101");

        GroupClassMember group =
                new GroupClassMember("MEM4", 1200, "Zumba");


        normal.attendSession();

        premium.attendSession();
        premium.attendSession();

        elite.attendSession();
        elite.attendSession();
        elite.attendSession();

        group.attendSession();


        System.out.println(classifyGeneration(normal));
        System.out.println(classifyGeneration(premium));
        System.out.println(classifyGeneration(elite));
        System.out.println(classifyGeneration(group));


        GymMember[] members = {
                normal,
                premium,
                elite,
                group
        };

        System.out.println(
                "Total Sessions: "
                + getTotalSessionsAttended(members)
        );


        normal.displayInfo();
        premium.displayInfo();
        elite.displayInfo();
        group.displayInfo();
    }
}
