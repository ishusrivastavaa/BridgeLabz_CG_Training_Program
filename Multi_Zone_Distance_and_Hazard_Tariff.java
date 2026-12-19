import java.util.Scanner;

public class Multi_Zone_Distance_and_Hazard_Tariff {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().toUpperCase().charAt(0);
        double weight = sc.nextDouble();
        String hazardous = sc.next();
        String priority = sc.next();

        double rate = 0;

        switch (zone) {
            case 'N':
                rate = 12;
                break;
            case 'S':
                rate = 15;
                break;
            case 'E':
                rate = 18;
                break;
            case 'W':
                rate = 14;
                break;
            default:
                System.out.println("Invalid Zone");
                sc.close();
                return;
        }

        double baseCharge = weight * rate;
        double heavyFee = 0;
        double hazardFee = 0;

        if (weight > 50) {
            heavyFee = baseCharge * 0.10;
        }

        if (hazardous.equalsIgnoreCase("Yes")) {
            hazardFee = 500;
        }

        double total = baseCharge + heavyFee + hazardFee;

        if (priority.equalsIgnoreCase("Yes")) {
            total = total * 1.25;
        }

        System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);

        
    }
}