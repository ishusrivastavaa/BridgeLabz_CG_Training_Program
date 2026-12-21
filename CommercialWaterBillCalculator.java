import java.util.Scanner;

public class CommercialWaterBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double usage = sc.nextDouble();
        double usageCharge;
        double rebate = 0;
        double levy = 0;

        if (usage <= 20) {
            usageCharge = usage * 15;
        }
        else if (usage <= 50) {
            usageCharge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            usageCharge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }

        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = usageCharge * 0.12;
        }

        double total = usageCharge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f", usageCharge);

        if (usage < 15) {
            System.out.printf(" | Rebate: Rs %.2f", rebate);
        }
        else if (usage > 60) {
            System.out.printf(" | Levy (12%%): Rs %.2f", levy);
        }

        System.out.printf(" | Total: Rs %.2f%n", total);

        sc.close();
    }
}