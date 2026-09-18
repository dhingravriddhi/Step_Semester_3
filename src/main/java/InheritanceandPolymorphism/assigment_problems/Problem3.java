package main.java.InheritanceandPolymorphism.assigment_problems;
class GymMember {
    private String memberId;
    private int monthlyFee;
    private int[] lateFeeHistory = new int[10];
    private int lateFeeCount = 0;
    public GymMember(String memberId, int monthlyFee) {
        this.memberId = memberId;
        this.monthlyFee = monthlyFee;
    }
    protected void chargeLateFee(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        lateFeeHistory[lateFeeCount] = amount;
        lateFeeCount++;
    }

    public int[] getLateFeeHistory() {

        int[] copy = new int[lateFeeCount];

        for (int i = 0; i < lateFeeCount; i++) {
            copy[i] = lateFeeHistory[i];
        }

        return copy;
    }

    public int getTotalLateFees() {

        int total = 0;

        for (int i = 0; i < lateFeeCount; i++) {
            total += lateFeeHistory[i];
        }

        return total;
    }
}


class PremiumMember extends GymMember {

    private String trainerName;

    public PremiumMember(String memberId, int monthlyFee,
                          String trainerName) {

        super(memberId, monthlyFee);
        this.trainerName = trainerName;
    }

    @Override
    protected void chargeLateFee(int amount) {

        super.chargeLateFee(amount / 2);
    }

    public String getTrainerName() {
        return trainerName;
    }
}


public class Problem3 {

    public static void main(String[] args) {

        GymMember normal =
                new GymMember("MEM1", 1000);

        PremiumMember premium =
                new PremiumMember("MEM2", 2000, "Coach Riya");


        normal.chargeLateFee(500);
        normal.chargeLateFee(300);

        premium.chargeLateFee(500);
        premium.chargeLateFee(300);


        System.out.println(
                "Normal Member Total: "
                + normal.getTotalLateFees()
        );

        System.out.println(
                "Premium Member Total: "
                + premium.getTotalLateFees()
        );


        System.out.println("Premium Late Fee History:");

        int[] history = premium.getLateFeeHistory();

        for (int fee : history) {
            System.out.println(fee);
        }


        // Defensive copy test
        history[0] = 9999;

        System.out.println(
                "Actual First Fee: "
                + premium.getLateFeeHistory()[0]
        );
    }
}