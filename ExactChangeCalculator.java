import java.util.Scanner;

public class ExactChangeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int paid = sc.nextInt();
        int fare = sc.nextInt();

        if (paid < fare) {
            System.out.println("Insufficient Payment");
            sc.close();
            return;
        }

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        boolean first = true;

        for (int note : denominations) {
            int count = change / note;

            if (count > 0) {
                if (!first) {
                    System.out.print(" | ");
                }

                System.out.print(note + "x" + count);
                first = false;
            }

            change = change % note;
        }

        System.out.println();
        sc.close();
    }
}