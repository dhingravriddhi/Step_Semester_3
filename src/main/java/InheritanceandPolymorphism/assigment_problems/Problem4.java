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
    public String displayInfo() {
        return "Standard | Sessions: " + sessionsAttended;
    }
}
class PremiumMember extends GymMember {
    private String trainerName;
    public PremiumMember(String memberId, int monthlyFee,
                          String trainerName) {
        super(memberId, monthlyFee);
        this.trainerName = trainerName;
    }
    public String getTrainerName() {
        return trainerName;
    }
    @Override
    public String displayInfo() {
        return "Premium | Trainer: "
                + trainerName
                + " | Sessions: "
                + getSessionsAttended();
    }
}
public class Problem4 {
    static String batchPrint(GymMember[] members) {
        StringBuilder sb = new StringBuilder();
        for (GymMember member : members) {
            sb.append(member.displayInfo());
            if (member instanceof PremiumMember) {
                PremiumMember p =
                        (PremiumMember) member;
                sb.append(
                        " [Trainer via downcast: "
                        + p.getTrainerName()
                        + "]"
                );
            }
            sb.append(" | ");
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        GymMember plain =
                new GymMember("MEM1", 1000);
        PremiumMember premium =
                new PremiumMember(
                        "MEM2",
                        2000,
                        "Coach Riya"
                );
        premium.attendSession();
        premium.attendSession();
        GymMember[] members = {
                plain,
                premium
        };
        System.out.println(
                batchPrint(members)
        );
        try {
            PremiumMember bad =
                    (PremiumMember) plain;
        } catch (ClassCastException e) {
            System.out.println(
                    "Bad cast caused ClassCastException"
            );
        }
    }
}