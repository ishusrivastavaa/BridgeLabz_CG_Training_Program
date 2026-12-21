import java.util.Scanner;

public class UniversityStandingConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double mark1 = sc.nextDouble();
        double mark2 = sc.nextDouble();
        double mark3 = sc.nextDouble();

        double percentage = (mark1 + mark2 + mark3) / 3.0;
        double score = percentage / 10.0;

        String standing;

        if (mark1 < 40 || mark2 < 40 || mark3 < 40 || score < 4.0) {
            standing = "Fail";
        }
        else if (score >= 8.5 && mark1 >= 50 && mark2 >= 50 && mark3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else {
            standing = "Pass";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s%n",
                percentage, score, standing);

        sc.close();
    }
}