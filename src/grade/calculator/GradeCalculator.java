/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package grade.calculator;

/**
 *
 * @author phath
 */import java.util.*;
public class GradeCalculator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
        // Display program header
        System.out.println("=================================");
        System.out.println("     GRADE CALCULATOR PROGRAM    ");
        System.out.println("=================================");
        
       
        System.out.print("Enter student name: ");
        String studentName = scanner.nextLine();
        
        System.out.print("Enter Marks (0-100): ");
        
       
        if (scanner.hasNextDouble()) {
            double score = scanner.nextDouble();
            
            // Calculate and display the grade
            calculateAndDisplayGrade(studentName, score);
        } else {
            System.out.println("Error: Please enter a valid number.");
        }
        
        scanner.close();
        
        
        System.out.println("\n=================================");
        System.out.println("     Program completed successfully");
        System.out.println("=================================");
    }
    

    public static void calculateAndDisplayGrade(String studentName, double score) {
        char letterGrade;
        String gradeMessage;
        
        // Validate score range
        if (score < 0 || score > 100) {
            System.out.println("Error: Score must be between 0 and 100.");
            return;
        }
        
        // Determine letter grade using if-else statements
        if (score >= 90) {
            letterGrade = 'A';
            gradeMessage = "Outstanding work!";
        } else if (score >= 80) {
            letterGrade = 'B';
            gradeMessage = "Good job!";
        } else if (score >= 70) {
            letterGrade = 'C';
            gradeMessage = "Satisfactory.";
        } else if (score >= 60) {
            letterGrade = 'D';
            gradeMessage = "There's room for improvement.";
        } else {
            letterGrade = 'F';
            gradeMessage = "Needs support classes ASAP!";
        }
        
        
        String plusMinus = "";
        if (score >= 60 && letterGrade != 'F') {
            int lastDigit = (int)score % 10;
            if (lastDigit >= 7) {
                plusMinus = "+";
            } else if (lastDigit <= 3) {
                plusMinus = "-";
            }
        }
        
        // Display results
        System.out.println("\n----- GRADE REPORT -----");
        System.out.println("Student: " + studentName);
        System.out.printf("Score: %.2f\n", score);
        System.out.println("Letter Grade: " + letterGrade + plusMinus);
        System.out.println("Message: " + gradeMessage);
        
        // Additional feedback based on grade
        if (letterGrade == 'A') {
            System.out.println("Outstanding performance!");
        } else if (letterGrade == 'B') {
            System.out.println("Well done!");
        } else if (letterGrade == 'C') {
            System.out.println("Keep studying!");
        } else if (letterGrade == 'D') {
            System.out.println("ou can do better!");
        } else {
            System.out.println("Let's work together to improve!");
        }
    }
}
    
    

