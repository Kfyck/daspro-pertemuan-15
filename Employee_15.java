import java.util.Scanner;
public class Employee_15 {
    // Function to find maximum working hours
    public static int findMaxHours(int[] workingHours) {
        int max = workingHours[0];
        for (int i = 1; i < workingHours.length; i++) {
            if (workingHours[i] > max) {
                max = workingHours[i];
            }
        }
        return max;
    }
    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        } else {
            return "NO OVERTIME";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        while (n <= 0) {
            System.out.print("Invalid number! Enter again: ");
            n = sc.nextInt();
            sc.nextLine();
        }
        String[] names = new String[n];
        int[][] hours = new int[n][5];
        int[] dailyTotals = new int[5];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.print("Enter employee name: ");
            names[i] = sc.nextLine();
            for (int j = 0; j < 5; j++) {
                int input;
                do {
                    System.out.print("Day " + (j + 1) + " hours: ");
                    input = sc.nextInt();
                    if (input < 0 || input > 12) {
                        System.out.println("Invalid hours, please try again!");
                    }
                } while (input < 0 || input > 12);

                hours[i][j] = input;
            }

            sc.nextLine();
        }
        System.out.println("\n===== EMPLOYEE SUMMARY =====");
        for (int i = 0; i < n; i++) {
            int totalHours = 0;
            for (int j = 0; j < 5; j++) {
                totalHours += hours[i][j];
                dailyTotals[j] += hours[i][j];
            }
            int maxHours = findMaxHours(hours[i]);

            String status = determineOvertimeStatus(totalHours);

            System.out.println("\nEmployee: " + names[i]);
            System.out.println("Total hours: " + totalHours);
            System.out.println("Maximum hours in one day: " + maxHours);
            System.out.println("Status: " + status);
        }
        System.out.println("\n===== DAILY TOTAL HOURS =====");
        int highestTotal = dailyTotals[0];
        int highestDay = 1;
        for (int i = 0; i < 5; i++) {
            System.out.println("Day " + (i + 1) + ": " + dailyTotals[i] + " hours");
            if (dailyTotals[i] > highestTotal) {
                highestTotal = dailyTotals[i];
                highestDay = i + 1;
            }
        }
        System.out.println("\n===== HIGHEST WORKING DAY =====");
        System.out.println("Day: " + highestDay);
        System.out.println("Total hours: " + highestTotal);

        sc.close();
    }
}
