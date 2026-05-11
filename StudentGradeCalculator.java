import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Student Grade Calculator – Project 2 for DecodeLabs Internship
 * 
 * This program takes marks for multiple subjects, calculates total,
 * average percentage, and assigns a letter grade (A-F).
 * 
 */
public class StudentGradeCalculator {

    private static final int GRADE_A_THRESHOLD = 90;
    private static final int GRADE_B_THRESHOLD = 80;
    private static final int GRADE_C_THRESHOLD = 70;
    private static final int GRADE_D_THRESHOLD = 60;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("   STUDENT GRADE CALCULATOR");
        System.out.println("=".repeat(50));

        // Get number of subjects
        int numSubjects = getPositiveInt(scanner, "Enter number of subjects: ");

        int[] marks = new int[numSubjects];

        // Input marks for each subject
        for (int i = 0; i < numSubjects; i++) {
            marks[i] = getValidatedMark(scanner, "Subject " + (i + 1));
        }

        // Calculations
        int total = calculateTotal(marks);
        double average = calculateAverage(total, numSubjects);
        String grade = determineGrade(average);

        // Display results
        displayResults(marks, total, average, grade);

        scanner.close();
    }

    private static int getPositiveInt(Scanner scanner, String prompt) {
        int value;
        while (true) {
            try {
                System.out.print(prompt);
                value = scanner.nextInt();
                if (value > 0)
                    break;
                System.out.println("Please enter a positive number.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Enter a whole number.");
                scanner.nextLine();
            }
        }
        return value;
    }

    private static int getValidatedMark(Scanner scanner, String subjectName) {
        int mark;
        while (true) {
            try {
                System.out.print(subjectName + " marks (0-100): ");
                mark = scanner.nextInt();
                if (mark >= 0 && mark <= 100)
                    break;
                System.out.println("Marks must be between 0 and 100.");
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }
        return mark;
    }

    private static int calculateTotal(int[] marks) {
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return sum;
    }

    private static double calculateAverage(int total, int count) {
        return (double) total / count;
    }

    private static String determineGrade(double average) {
        if (average >= GRADE_A_THRESHOLD)
            return "A";
        if (average >= GRADE_B_THRESHOLD)
            return "B";
        if (average >= GRADE_C_THRESHOLD)
            return "C";
        if (average >= GRADE_D_THRESHOLD)
            return "D";
        return "F";
    }

    private static void displayResults(int[] marks, int total, double average, String grade) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           RESULTS");
        System.out.println("=".repeat(50));

        for (int i = 0; i < marks.length; i++) {
            System.out.printf("Subject %d: %3d marks\n", i + 1, marks[i]);
        }

        System.out.println("-".repeat(50));
        System.out.println("Total Marks: " + total);
        System.out.printf("Average Percentage: %.2f%%\n", average);
        System.out.println("Grade: " + grade);
        System.out.println("Status: " + (average >= GRADE_D_THRESHOLD ? "PASS" : "FAIL"));
        System.out.println("=".repeat(50));
    }
}