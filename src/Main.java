import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // TODO: Replace these with your actual name and student ID
        String studentName = "Your Name";
        String studentID = "123456";
        
        // Print student information
        System.out.println("Student Name: " + studentName);
        System.out.println("Student ID: " + studentID);
        System.out.println();
        
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);
        
        // TODO: Read the first integer from the user
        System.out.print("Enter the first number: ");
        int firstNumber = scanner.nextInt();
        
        // TODO: Read the second integer from the user
        System.out.print("Enter the second number: ");
        int secondNumber = scanner.nextInt();
        
        // TODO: Calculate the sum of the two numbers
        int sum = firstNumber + secondNumber;
        
        // TODO: Print the result
        System.out.println("The sum is: " + sum);
        
        // Close the scanner
        scanner.close();
    }
}
