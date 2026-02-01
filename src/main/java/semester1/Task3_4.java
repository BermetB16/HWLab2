package semester1;

import java.util.Scanner;

public class Task3_4 {
    public static void main(String[] args) {
      //  1
       evenSumOddProduct();

   //     2
        twoEvenNumbers();

 //       3
       yearIsSpacial();

     //   4
       sumThreeDigits();
    }
    static void evenSumOddProduct(){
        Scanner scanner = new Scanner(System.in);
        int n1 = scanner.nextInt();
        int n2 = scanner.nextInt();
        int sum = n1 + n2;
        int product = n1 * n2;
        if (sum % 2 == 0 && product % 2 != 0) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }

    static void twoEvenNumbers(){
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        if (a % 2 == 0 & b % 2 == 0){
            System.out.println(true);
        } else if(a % 2 == 0 & c % 2 == 0){
            System.out.println(true);
        } else if (b % 2 == 0 & c % 2 == 0){
            System.out.println(true);
        } else {
            System.out.println(false);
        }
    }

    static void yearIsSpacial(){
        Scanner scanner = new Scanner(System.in);
        int year = scanner.nextInt();
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    static void sumThreeDigits(){
        Scanner scanner = new Scanner(System.in);
        double a1 = scanner.nextDouble();
        double b1 = scanner.nextDouble();
        int num1 = (int)(a1 * 1000);
        int num2 = (int)(b1 * 1000);

        if (num1 == num2) {
            System.out.println("They are the same up to three decimal places");
        } else {
            System.out.println("They are different");
        }
    }
}
