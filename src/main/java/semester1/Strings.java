package semester1;

public class Strings {
     static String name = "Ali";
     static int age = 20;

    public static void main(String[] args) {
        Strings str = new Strings();
        str.returnName("Jalal");
        str.returnAge(18);
        System.out.println(name);
        System.out.println(age);

      String[] shoppingList ={"Banana", "Bread", "Orange"};
    }

    void returnName(String name){
        System.out.println(name);
    }
    void returnAge(int age){
        System.out.println(age);
    }
}
