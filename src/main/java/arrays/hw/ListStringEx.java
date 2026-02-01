package arrays.hw;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class ListStringEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        ArrayList<String> list = new ArrayList<>();
//        int items = sc.nextInt();
//        for (int i = 0; i < items; i++) {
//            list.add(sc.nextLine());
//        }
//        System.out.println(list);

        String[][] strings = new String[2][5];
        for (int i = 0; i < strings.length; i ++){
            for (int k = 0; k < strings[i].length; k++){
                strings[i][k] = sc.nextLine();
            }
        }
        System.out.println(Arrays.deepToString(strings));
    }
}
