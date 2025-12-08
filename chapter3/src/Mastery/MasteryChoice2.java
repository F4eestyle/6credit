package Mastery;

public class MasteryChoice2 {

public static void main(String[] args) {
    int width = 15;
    int height = 7;

    for (int row = 0; row < height; row++) {
        // Top or bottom row = full line of *
        if (row == 0 || row == height - 1) {
            for (int col = 0; col < width; col++) {
                System.out.print("*");
            }
        } else {
            // Middle rows = * + spaces + *
            System.out.print("*");
            for (int col = 0; col < width - 2; col++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }
        System.out.println();
    }
}
}