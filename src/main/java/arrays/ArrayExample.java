package arrays;

public class ArrayExample {
    public static void main(String[] args) {
        int [] array = new int[3];

        int []arrayWithElements = {2,3,4};
        for(int i = 0; i < arrayWithElements.length; i ++ ){
            arrayWithElements[i] = i;
            System.out.print(arrayWithElements[i] + " ");
        }
       // System.out.println(Arrays.toString(array));
       // System.out.println(array[0]);
        for(int i = 0; i < array.length; i ++ ){
            array[i] = i;
            System.out.println(array[i]);
        }

    }
}
