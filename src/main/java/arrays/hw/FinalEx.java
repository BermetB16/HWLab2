package arrays.hw;
import java.util.Scanner;

public class FinalEx {
        static final String SPECIES = "Feline";
        static final int MAX_LIVES = 9;

        public static void main(String[] args) {
            // A final local variable
            final String shelterName = "Happy Paws Sanctuary";

            System.out.println("Welcome to " + shelterName);
            System.out.println("All our animals are of the species: " + SPECIES);

            printCatInfo("Murka", 8);

            // shelterName = "Sad Paws"; // <--- THIS WOULD CAUSE AN ERROR
        }

        static void printCatInfo(String name, int age) {
            // Using final here ensures 'catName' won't be accidentally changed inside the method
            final String catName = name;

            System.out.println("Name: " + catName);
            System.out.println("Standard Lives: " + MAX_LIVES);
            System.out.println("Age: " + age);
        }
    }
