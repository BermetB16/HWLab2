package semester1;

import java.util.Scanner;
public class HW5_1 {
    public static void main(String[] args) {
        HW5();
    }
    static void HW5(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Input a month");
        int month=sc.nextInt();
        System.out.println("input a year");
        int year= sc.nextInt();
        switch (month){
            case 4:
                System.out.println(" april " + " " +  year + " has 30 days ");
                break;
            case 6:
                System.out.println("june has 30 days ");
                break ;
            case 9:
                System.out.println("september has 30 days");
                break;
            case 11:
                System.out.println("november has 30 days");
                break;

            case 5:
                System.out.println("may has 31 days");
                break;
            case 1 :
                System.out.println("january has 31 days");
                break;
            case 7:
                System.out.println("july has 31 days");
                break;
            case 8 :
                System.out.println("august has 31 days");
            case 3:
                System.out.println("march has 31 days");
                break;
            case 10 :
                System.out.println("october has 31 days");
                break;
            case 12:
                System.out.println("december has 31 days");
                break;
            case 2:
                if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
                    System.out.println("  February has 29 days ");
                }else{
                    System.out.println("  February has 28 days ");

                }
                break;
            default:
                System.out.println("this month does not exist");
        }
    }
}