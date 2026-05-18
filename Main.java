import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Marks: ");

        try {

            int marks = input.nextInt();

            // Exception Handling
            if(marks < 0 || marks > 100)
                throw new Exception("Invalid Marks");

            String grade;

            // Grade Calculation
            if(marks >= 80)
                grade = "A";
            else if(marks >= 70)
                grade = "B";
            else if(marks >= 60)
                grade = "C";
            else
                grade = "Fail";

            // Percentage Calculation
            double percentage = (marks / 100.0) * 100;

            // Output
            System.out.println("\nStudent Record");
            System.out.println("Student: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            // Pass / Fail
            if(marks >= 50)
                System.out.println("Status: Pass");
            else
                System.out.println("Status: Fail");

        } catch(Exception e) {

            System.out.println(e.getMessage());
        }

        input.close();
    }
}