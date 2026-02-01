package arrays.lab2;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


public class Lab2 {
    static final int MAX_GRADE = 5;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        String continueChoice;

        do {
            ArrayList<String> listOfSubjects = new ArrayList<>();
            ArrayList<Integer> listOfGrades = new ArrayList<>();

            System.out.println("\n--- New Entry ---");
            System.out.print("Enter student name: ");
            String studentName = sc.nextLine();

            System.out.print("Enter amount of subjects: ");
            int items = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter subject names: ");
            for (int i = 0; i < items; i++) {
                listOfSubjects.add(sc.nextLine());
            }

            System.out.println("\n" + studentName + "'s Report Card:");
            double sum = 0;
            for (int i = 0; i < items; i++) {
                int randomGrade = rand.nextInt(MAX_GRADE) + 1;
                listOfGrades.add(randomGrade);
                sum += randomGrade;
                System.out.println("- " + listOfSubjects.get(i) + ": " + randomGrade);
            }

            double gpa = sum / items;
            System.out.printf("Total GPA: %.2f%n", gpa);

            System.out.print("\nDo you want to search for another student? (yes/no): ");
            continueChoice = sc.nextLine().toLowerCase();

        } while (continueChoice.equals("yes") || continueChoice.equals("y"));

        System.out.println("Goodbye!");
        sc.close();
    }
}