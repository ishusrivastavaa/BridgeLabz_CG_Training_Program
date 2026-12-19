import java.util.Scanner;

public class  CalendarNextDayDateRollover_Calculator{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String date = sc.next();
        String[] parts = date.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        int daysInMonth;

        boolean isLeapYear = (year % 400 == 0) ||
                             (year % 4 == 0 && year % 100 != 0);

        switch (month) {
            case 4:
            case 6:
            case 9:
            case 11:
                daysInMonth = 30;
                break;

            case 2:
                daysInMonth = isLeapYear ? 29 : 28;
                break;

            default:
                daysInMonth = 31;
        }

        day++;

        if (day > daysInMonth) {
            day = 1;
            month++;
        }

        if (month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n",
                          day, month, year);

        sc.close();
    }
}
