package arrays.hw;

import java.util.Scanner;

public class StaticEx {
   static String cat;
    static int age;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose your cat: 1 Murka, 2 Bars");
       int choice =  sc.nextInt();
        switch (choice){
            case 1:
                catMurka();
                break;
            case 2:
                catBars();
                break;
            default:
                System.out.println("There is no such cat!");
        }

    }

  static void catMurka(){
        cat = "Murka";
        age = 8;
      System.out.println("Her name is " + cat);
      System.out.println("Her age is " + age);
      System.out.println("Murka: " + "Mrrrr");
    }
    static void catBars(){
        cat = "Bars";
        age = 4;
        System.out.println("His name is " + cat);
        System.out.println("His age is " + age);
        System.out.println("Bars: " + ">^< meow!");
    }
}
