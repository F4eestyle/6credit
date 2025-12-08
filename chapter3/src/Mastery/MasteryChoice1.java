package Mastery;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class MasteryChoice1 {

	 public static void main(String[] args)
	    {


		 String[] labels = {" B ", " I ", " N ", " G ", " O "};
	        int[][] card = new int[5][5];

	        // Generate each column
	        generateColumn(card, 0, 1, 15);   // B
	        generateColumn(card, 1, 16, 30);  // I
	        generateColumn(card, 2, 31, 45);  // N
	        generateColumn(card, 3, 46, 60);  // G
	        generateColumn(card, 4, 61, 75);  // O

	        // Display the card
	        printCard(card, labels);
	    }

	    // Generates unique numbers for each column
	    public static void generateColumn(int[][] card, int col, int min, int max) {
	        Random rand = new Random();
	        Set<Integer> used = new HashSet<>();

	        for (int row = 0; row < 5; row++) {
	            // Skip the middle space for N column
	            if (col == 2 && row == 2) {
	                card[row][col] = 0; // Free space marker
	                continue;
	            }

	            int num;
	            do {
	                num = rand.nextInt(max - min + 1) + min;
	            } while (used.contains(num));

	            used.add(num);
	            card[row][col] = num;
	        }
	    }

	    // Prints the bingo card in a formatted layout
	    public static void printCard(int[][] card, String[] labels) {
	        // Print column headers
	        for (String label : labels) {
	            System.out.print(label + " ");
	        }
	        System.out.println();
	        System.out.println("--------------------------");

	        // Print rows
	        for (int row = 0; row < 5; row++) {
	            for (int col = 0; col < 5; col++) {
	                if (col == 2 && row == 2) {
	                    System.out.print(" FS "); // Free Space
	                } else {
	                    System.out.printf("%2d  ", card[row][col]);
	                }
	            }
	            System.out.println();
	        }
	    }
	}