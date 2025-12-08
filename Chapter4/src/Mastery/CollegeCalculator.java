package Mastery;




import java.util.Scanner;

public class CollegeCalculator {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
			double totalExpenses = 0;
			double totalOffsets = 0;
			double amount;

			System.out.println("Enter yearly expenses (enter -1 to stop):");
			while (true) {
			    System.out.print("Expense amount: ");
			    amount = input.nextDouble();
			    if (amount == -1) break;
			    totalExpenses += amount;
			}

			System.out.println("\nEnter scholarships/offset costs (enter -1 to stop):");
			while (true) {
			    System.out.print("Offset amount: ");
			    amount = input.nextDouble();
			    if (amount == -1) break;
			    totalOffsets += amount;
			}

			double finalCost = totalExpenses - totalOffsets;

			System.out.println("\nTotal expenses: $" + totalExpenses);
			System.out.println("Total offsets: $" + totalOffsets);
			System.out.println("You will need: $" + finalCost + " for the school year.");
		}
    }
}
