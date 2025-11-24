package skillbuilders;

public class AboutMe 
{
    public static void main(String[] args)
    {
        // Basic Information
        System.out.println("======================================");
        System.out.println("              About Me");
        System.out.println("======================================");
        System.out.println("Name: Lucas B");
        System.out.println("Last Name: Abdala");
        System.out.println("School: Cresent Heights");
        System.out.println("Motto: Go CH Cowboys!");
        System.out.println();

        // Class Description
        System.out.println("My Weekly Classes:");
        System.out.println("--------------------------------------");
        System.out.println("Monday, Wednesday, some Fridays:");
        System.out.println("- Computer Science (8:55)");
        System.out.println("- Sports Performance (10:28)");
        System.out.println("- Social Studies (12:34)");
        System.out.println("- Science (2:07)");
        System.out.println();

        System.out.println("Tuesday, Thursday, some Fridays:");
        System.out.println("- Sports Performance (8:55)");
        System.out.println("- Computer Science (10:28)");
        System.out.println("- Science (12:34)");
        System.out.println("- Social Studies (2:07)");
        System.out.println();

        // Schedule Table
        System.out.println("======================================");
        System.out.println("         Class Schedule Table");
        System.out.println("======================================");

        System.out.printf("%-15s %15s %15s\n", "Day", "Start Time", "End Time");
        System.out.println("-----------------------------------------------------------");

        System.out.printf("%-15s %15s %15s\n", "Monday",    "8:55 AM",  "10:25 AM");
        System.out.printf("%-15s %15s %15s\n", "Tuesday",   "10:28 AM", "11:58 AM");
        System.out.printf("%-15s %15s %15s\n", "Wednesday", "12:34 PM", "2:04 PM");
        System.out.printf("%-15s %15s %15s\n", "Thursday",  "2:07 PM",  "3:37 PM");
        System.out.printf("%-15s %15s %15s\n", "Friday",    "8:55 AM (FP1-4)", "12:47 PM");

        System.out.println("-----------------------------------------------------------");
    }
}

