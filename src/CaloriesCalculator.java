import java.util.Scanner;

public class CaloriesCalculator {
    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     System.out.println("--- Calories Calculator ---");

     System.out.print("Enter duration for Running (minutes): ");
     Double runningMinutes = scanner.nextDouble();
     Double runningCalories = calculateRunningCalories(runningMinutes);
     System.out.printf("Calories burned from Running: %.2f calories%n", runningCalories );

     System.out.print("Enter duration for Push-ups (minutes):");
     Double pushupMinutes = scanner.nextDouble();
     Double pushupCalories = calculatePushupCalories(pushupMinutes);
     System.out.printf("Calories burned from Push-ups: %.2f calories%n", pushupCalories);

     System.out.print("Enter duration for Planks(minutes): ");
     double plankMinutes = scanner.nextDouble();
     double plankCalories = calculatePlankCalories(plankMinutes);
     System.out.printf("Calories burned from Plank: %.2f calories%n", plankCalories);

     double totalCalories = runningCalories + pushupCalories + plankCalories;
     System.out.printf("%nTotal calories burned from all activities: %.2f calories %n", totalCalories);

     scanner.close();
}

        public static double 
        calculateRunningCalories(double minutes) {
            return (minutes / 5.0) * 60;
        }
            
        public static double 
        calculatePushupCalories(double minutes) {
            return (minutes / 30.0) * 200;
        }

        public static double 
        calculatePlankCalories(double minutes) {
            return minutes * 5;
    }
}
