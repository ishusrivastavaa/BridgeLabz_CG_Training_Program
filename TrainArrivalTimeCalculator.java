import java.util.Scanner;

public class TrainArrivalTimeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String departure = sc.next();
        int duration = sc.nextInt();

        String[] time = departure.split(":");

        int hour = Integer.parseInt(time[0]);
        int minute = Integer.parseInt(time[1]);

        int totalMinutes = hour * 60 + minute + duration;

        int days = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        System.out.printf("Arrival Time: %02d:%02d", arrivalHour, arrivalMinute);

        if (days == 1) {
            System.out.print(" (+1 day)");
        }
        else if (days > 1) {
            System.out.print(" (+" + days + " days)");
        }

        System.out.println();
        sc.close();
    }
}