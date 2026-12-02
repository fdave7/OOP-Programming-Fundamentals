import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] names = new String[5];
        int[] marks = new int[5];
        int total = 0;

        System.out.println("STUDENT MARKS MANAGEMENT SYSTEM");

        // Collect student information
        for (int i = 0; i < 5; i++) {

            System.out.print("Enter student name: ");
            names[i] = input.nextLine();

            System.out.print("Enter marks: ");
            marks[i] = input.nextInt();
            input.nextLine();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks. Try again.");
                i--;
                continue;
            }

            total += marks[i];
        }

        // Calculate average
        double average = (double) total / 5;

        // Display student results
        System.out.println("\nSTUDENT RESULTS");

        for (int i = 0; i < 5; i++) {

            System.out.println("\nName: " + names[i]);
            System.out.println("Marks: " + marks[i]);

            if (marks[i] >= 80) {
                System.out.println("Grade: A");
            } else if (marks[i] >= 70) {
                System.out.println("Grade: B");
            } else if (marks[i] >= 60) {
                System.out.println("Grade: C");
            } else if (marks[i] >= 50) {
                System.out.println("Grade: D");
            } else {
                System.out.println("Grade: E");
            }

            if (marks[i] >= 50) {
                System.out.println("Status: PASS");
            } else {
                System.out.println("Status: FAIL");
            }
        }

        // Display class summary
        System.out.println("\nCLASS SUMMARY");
        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        if (average >= 50) {
            System.out.println("Overall Performance: GOOD");
        } else {
            System.out.println("Overall Performance: NEEDS IMPROVEMENT");
        }

        // While loop
        int count = 1;

        while (count <= 5) {
            System.out.println("Student number: " + count);
            count++;
        }

        // Switch statement
        System.out.println("\n1. View Average");
        System.out.println("2. View Total Marks");
        System.out.print("Choose an option: ");

        int option = input.nextInt();

        switch (option) {
            case 1:
                System.out.println("Average: " + average);
                break;

            case 2:
                System.out.println("Total: " + total);
                break;

            default:
                System.out.println("Invalid option");
        }

        input.close();
    }
}
