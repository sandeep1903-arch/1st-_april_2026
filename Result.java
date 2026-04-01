import java.util.Scanner;

public class Result {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks[] = new int[5];
        int total = 0;
        double average;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks of subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid marks! Enter between 0 and 100.");
                i--; 
            }
        }

        System.out.println("\nSubject-wise Status:");
        for (int i = 0; i < 5; i++) {
            if (marks[i] < 40) {
                System.out.println("Subject " + (i + 1) + ": Below 40");
            } else {
                System.out.println("Subject " + (i + 1) + ": Above 40");
            }
        }

        for (int i = 0; i < 5; i++) {
            total += marks[i];
        }

        average = total / 5.0;

        char grade;
       
        if (average >= 90) {
            grade = 'A';
        
        } else if (average >= 75) {
            grade = 'B';
           
        } else if (average >= 60) {
            grade = 'C';
            
        } else if (average >= 50) {
            grade = 'D';
         
        } else {
            grade = 'F';
           
        }
        
        System.out.println("\nTotal Marks = " + total);
        System.out.println("Average Marks = " + average);
        System.out.println("Grade = " + grade);

       
        
    }
}