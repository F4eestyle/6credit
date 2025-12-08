package Mastery;

import java.util.Scanner;

public class PizzaCost {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
			System.out.print("Enter pizza diameter in inches: ");
			double diameter = input.nextDouble();

			double labor = 0.75;
			double rent = 1.00;
			double materials = 0.05 * diameter * diameter;

			double totalCost = labor + rent + materials;

			System.out.println("Cost to make the pizza: $" + totalCost);
		}
    }
}

