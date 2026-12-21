import java.util.Scanner;

public class HotelRoomTariffCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char roomType = sc.next().toUpperCase().charAt(0);
        int nights = sc.nextInt();
        String peakSeason = sc.next();
        String weekend = sc.next();
        String breakfast = sc.next();

        double nightlyRate = 0;

        switch (roomType) {
            case 'S':
                nightlyRate = 2500;
                break;
            case 'D':
                nightlyRate = 4000;
                break;
            case 'U':
                nightlyRate = 7000;
                break;
            default:
                System.out.println("Invalid Room Type");
                sc.close();
                return;
        }

        if (peakSeason.equalsIgnoreCase("Yes")) {
            nightlyRate += nightlyRate * 0.25;
        }

        if (weekend.equalsIgnoreCase("Yes")) {
            nightlyRate += 500;
        }

        if (breakfast.equalsIgnoreCase("Yes")) {
            nightlyRate += 350;
        }

        double totalBill = nightlyRate * nights;

        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);

        sc.close();
    }
}
