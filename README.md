# jobsheet 8 

**Name:** Ilyasa Aghlazabarjad Saleksa  
**NIM:** 264107020234  
**Prodi:** Computer Science  
**Class:** TI-1I  

## Objective
1. Students are able to review the concepts of one-dimensional arrays, two-dimensional arrays,
and functions in Java.
2. Students are able to choose the right array structure (1D or 2D) based on the needs of a case
study.
3. Students are able to separate program logic into functions that are called from main

## Assignment
### Assignment 1
```java
import java.util.Scanner;
public class Internet15 {
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      double[] testResult = new double[5];
      int failedCount = 0;
      
      for(int i = 0; i < 5; i++){
        System.out.print("Test # " + (i+1) + " (Mbps): ");
        testResult[i] = sc.nextDouble();
        if (testResult[i] == 0) {
            failedCount++;
        }
      }
      System.out.println("Failed count: " + failedCount);
    
    double avarages = calculateAvarage(testResult, failedCount);

    String status = determineStatus(avarages);

    System.out.println("Avarage speed: " + avarages + "Mbps");
    System.out.println("Status " + status);
    }

    public static double calculateAvarage(double[] testResult, int  failedCount){
        double total = 0;
        int succesCount = testResult.length - failedCount;

        for (double value : testResult){
            total += value;
        }
        if (succesCount == 0) {
            return 0;
        }
        return total / succesCount;
    }
    public static String determineStatus(double calculateAvarage){
        if (calculateAvarage >= 20) {
            return "acceptable";
        }
        else{
            return "not acceptable";
        }
    }
}
```
### Assignment 2
```java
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
```
### Assignment 3
```java
import java.util.Scanner;
public class StudentGrade15 {
    public static double calculateFinalGrade(double quiz,double midterm,double finalExam,double averageAssignment) {
        double finalGrade =(quiz * 0.35) + (midterm * 0.15) + (finalExam * 0.30) + (averageAssignment * 0.20);
        return finalGrade;
    }
    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        } else {
            return "FAIL";
        }
    }
    public static double inputScore(Scanner sc, String label) {
        double score;
        do {
            System.out.print("Enter " + label + " score (0-100): ");
            score = sc.nextDouble();

            if (score < 0 || score > 100) {
                System.out.println("Invalid score, please try again!");
            }

        } while (score < 0 || score > 100);

        return score;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalStudents = 0;
        int passedStudents = 0;
        int failedStudents = 0;

        String answer;

        do {

            System.out.println("\n===== STUDENT GRADE INPUT =====");

            sc.nextLine();

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            double quiz = inputScore(sc, "Quiz");

            double midterm = inputScore(sc, "Midterm");

            double finalExam = inputScore(sc, "Final Exam");

            double[] assignments = new double[5];

            double totalAssignment = 0;

            System.out.println("\n===== ASSIGNMENT SCORES =====");

            for (int i = 0; i < assignments.length; i++) {

                assignments[i] = inputScore(sc, "Assignment " + (i + 1));

                totalAssignment += assignments[i];
            }

            double averageAssignment = totalAssignment / assignments.length;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, averageAssignment);

            String status = determineStatus(finalGrade);

            totalStudents++;

            if (status.equals("PASS")) {
                passedStudents++;
            } else {
                failedStudents++;
            }

            System.out.println("\n===== STUDENT RESULT =====");

            System.out.println("Student name: " + name);
            System.out.println("Quiz: " + quiz);
            System.out.println("Midterm: " + midterm);
            System.out.println("Final Exam: " + finalExam);

            System.out.printf("Average Assignment: %.2f%n", averageAssignment);

            System.out.printf("Final Grade: %.2f%n", finalGrade);

            System.out.println("Status: " + status);

            do {
                System.out.print(
                    "\nAdd another student? (y/n): "
                );

                answer = sc.next();

                if (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n")) {

                    System.out.println("Invalid input! Enter y or n.");
                }

            } while (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n"));

        } while (answer.equalsIgnoreCase("y"));

        System.out.println("\n===== CLASS SUMMARY =====");

        System.out.println("Total students: " + totalStudents);
        System.out.println("Passed students: " + passedStudents);
        System.out.println("Failed students: " + failedStudents);

        System.out.println("\nProgram finished.");

        sc.close();
    }
}
```
