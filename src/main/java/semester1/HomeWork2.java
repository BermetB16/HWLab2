package semester1;

import java.util.Scanner;

public class HomeWork2 {
    public static void main(String[] args) {
        //  //1
       whatTemperature();
        //  //2
        yourBirthDate();
        //   //3
        rectanglesAreaPerimeter();
        //    //4
       circleAreaCircumference();

        //5
        exercise();

    }

    static void whatTemperature(){
         Scanner scanner = new Scanner(System.in);
         System.out.println("Please enter the temperature: ");
         int temp = scanner.nextInt();
       System.out.println("The weather is: " + temp);
    }

    static void yourBirthDate(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter your day of birth: ");
        int day = scanner.nextInt();
        System.out.println("Please enter your month of birth: ");
        int month = scanner.nextInt();
        System.out.println("Please enter your year of birth: ");
        int year = scanner.nextInt();
       System.out.println(day + ":" + month + ":" + year);
    }

    static void rectanglesAreaPerimeter(){
        Scanner scanner = new Scanner(System.in);
        double a = scanner.nextDouble();
        double b = scanner.nextDouble();
        double area = a * b;
        double perimeter = 2 *(a + b);
        System.out.println(area);
        System.out.println(perimeter);
    }

    static void circleAreaCircumference(){
        Scanner scanner = new Scanner(System.in);
        double r = scanner.nextDouble();
        double pi = 3.1416;
       double area = pi * r * r;
       double circumference = 2 * pi * r;
       System.out.println(area);
       System.out.println(circumference);
    }

    static void exercise(){
        Scanner scanner = new Scanner(System.in);
        double x = scanner.nextDouble();
        double y = 5 * x * x + 2 * x + 11;
        System.out.println(y);
    }
}
