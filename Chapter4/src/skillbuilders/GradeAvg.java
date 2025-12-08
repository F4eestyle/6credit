package skillbuilders;

import java.util.Scanner;

public class GradeAvg {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int grade;
        double total = 0;  // must be double to allow real division

        // Ask for 5 grades
        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter grade " + i + ": ");
            grade = input.nextInt();
            total += grade;   // using += operator
        }

        // Calculate average
        double average = total / 5.0;   // real division

        // Display formatted average as a percentage
        System.out.printf("Average grade: %.2f%%%n", average);

        input.close();
    }
}