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
                System.out.println(
                    "Invalid score, please try again!"
                );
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

            // Input student name
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            // Input examination scores
            double quiz = inputScore(sc, "Quiz");

            double midterm = inputScore(sc, "Midterm");

            double finalExam = inputScore(sc, "Final Exam");

            // Input 5 assignment scores
            double[] assignments = new double[5];

            double totalAssignment = 0;

            System.out.println("\n===== ASSIGNMENT SCORES =====");

            for (int i = 0; i < assignments.length; i++) {

                assignments[i] = inputScore(
                    sc, "Assignment " + (i + 1)
                );

                totalAssignment += assignments[i];
            }

            // Calculate average assignment
            double averageAssignment =
                    totalAssignment / assignments.length;

            // Calculate final grade
            double finalGrade = calculateFinalGrade(
                quiz,
                midterm,
                finalExam,
                averageAssignment
            );

            // Determine status
            String status = determineStatus(finalGrade);

            // Count students
            totalStudents++;

            if (status.equals("PASS")) {
                passedStudents++;
            } else {
                failedStudents++;
            }

            // Display student result
            System.out.println("\n===== STUDENT RESULT =====");

            System.out.println("Student name: " + name);
            System.out.println("Quiz: " + quiz);
            System.out.println("Midterm: " + midterm);
            System.out.println("Final Exam: " + finalExam);

            System.out.printf(
                "Average Assignment: %.2f%n",
                averageAssignment
            );

            System.out.printf(
                "Final Grade: %.2f%n",
                finalGrade
            );

            System.out.println("Status: " + status);

            // Ask to add another student
            do {
                System.out.print(
                    "\nAdd another student? (y/n): "
                );

                answer = sc.next();

                if (!answer.equalsIgnoreCase("y") &&
                    !answer.equalsIgnoreCase("n")) {

                    System.out.println(
                        "Invalid input! Enter y or n."
                    );
                }

            } while (!answer.equalsIgnoreCase("y") &&
                     !answer.equalsIgnoreCase("n"));

        } while (answer.equalsIgnoreCase("y"));

        // Display final summary
        System.out.println("\n===== CLASS SUMMARY =====");

        System.out.println("Total students: " + totalStudents);
        System.out.println("Passed students: " + passedStudents);
        System.out.println("Failed students: " + failedStudents);

        System.out.println("\nProgram finished.");

        sc.close();
    }
}

