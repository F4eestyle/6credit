package Mastery;

import java.util.Scanner;

public class ObjectHeight {
    public static void main(String[] args) {
    	
        try (Scanner input = new Scanner(System.in)) {
			System.out.print("Enter a time less than 4.5 seconds: ");
			double t = input.nextDouble();

			while (t >= 4.5 || t < 0) {
			    System.out.print("Invalid. Enter time < 4.5: ");
			    t = input.nextDouble();
			}

			double height = 100 - 4.9 * t * t;

			System.out.println("Height of the object at " + t + " seconds is: " + height + " meters");
		}
    }
}
