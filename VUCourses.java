package vupay;

import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {
        // We use a Scanner to listen to what the user types in the console
        Scanner input = new Scanner(System.in);

        // Prompt the user for the code as requested in the exam [cite: 25]
        System.out.println("Welcome to Victoria University Kampala");
        System.out.print("Please enter your Module Code (BSF, BIT, BCS, or BCE): ");
        String enteredCode = input.nextLine();

        // Variables to hold the details we find [cite: 24]
        String courseName = "";
        String courseFees = "";
        boolean isCodeValid = true;

        // Logic to match the code to the university's table [cite: 22]
        // We use .equalsIgnoreCase so 'bit' works just as well as 'BIT'
        if (enteredCode.equalsIgnoreCase("BSF")) {
            courseName = "BSc. Software Engineering";
            courseFees = "900,000";
        } else if (enteredCode.equalsIgnoreCase("BIT")) {
            courseName = "BSc. Information Technology";
            courseFees = "750,000";
        } else if (enteredCode.equalsIgnoreCase("BCS")) {
            courseName = "BSc. Computer Science";
            courseFees = "800,000";
        } else if (enteredCode.equalsIgnoreCase("BCE")) {
            courseName = "BSc. Computer Engineering";
            courseFees = "950,000";
        } else {
            // If the code doesn't match anything in the table [cite: 26]
            isCodeValid = false;
        }

        // Final output display
        if (isCodeValid) {
            System.out.println("\n--- Course Enrollment Details ---");
            System.out.println("Module: " + courseName);
            System.out.println("Tuition: UGX " + courseFees);
        } else {
            // Specific error message required by your prompt [cite: 26]
            System.out.println("\nWrong Module Code details");
        }

        input.close();
    }
}