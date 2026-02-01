package bubblesort;

import java.util.Arrays;

public class Bubble1 {
    public static void main(String[] args) {

        int[] array = { 4, 3, 5, 1, 2 };
        bubblesort(array);
        System.out.println(Arrays.toString(array));
    }

    static void bubblesort(int[] arrays) {
        Boolean swapped;
                for (int i = 0; i < arrays.length; i++) {
            swapped = false;
            for (int j = 1; j < arrays.length - i; j++) {

                if (arrays[j] < arrays[j - 1]) {
                    int temp = arrays[j];
                    arrays[j] = arrays[j - 1];
                    arrays[j - 1] = temp;
                    swapped = true;

                }
            }
            if (!swapped) {
                break;
            }
        }

    }
}
