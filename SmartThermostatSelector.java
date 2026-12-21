import java.util.Scanner;

public class SmartThermostatSelector {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char season = sc.next().toUpperCase().charAt(0);
        double temperature = sc.nextDouble();

        String seasonName;
        String mode;

        if (season == 'S') {
            seasonName = "Summer";

            if (temperature > 28) {
                mode = "High Cool";
            } 
            else if (temperature >= 23) {
                mode = "Eco Cool";
            } 
            else {
                mode = "Fan Only";
            }
        } 
        else if (season == 'W') {
            seasonName = "Winter";

            if (temperature < 16) {
                mode = "High Heat";
            } 
            else if (temperature <= 22) {
                mode = "Eco Heat";
            } 
            else {
                mode = "Fan Only";
            }
        } 
        else {
            System.out.println("Invalid Season");
            sc.close();
            return;
        }

        System.out.printf("Season: %s | Temp: %s C -> Mode: %s%n",
                seasonName, new java.text.DecimalFormat("0.##").format(temperature), mode);
    }
}