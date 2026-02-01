package selectionsort;

import java.util.Arrays;

public class Selection {
    public static void main(String[] args) {

        int[] array = { 10, 50, 30, 60, 20, 1 };
        selectionsort(array);
        System.out.println(Arrays.toString(array));
    }

    static void selectionsort(int[] array) {
        for (int i = 0; i < array.length; i++) {

            int last = array.length - i - 1;
            int maxIndex = greater(array, 0, last);


            swap(array,  maxIndex,last);
        }
    }

    static int greater(int[] array, int start, int last) {
        int max = start;
        for (int i = 0; i <= last; i++) {
            if (array[max] < array[i]) {
                max = i;

            }
        }
        return max;
    }

    static void swap(int[] array, int first, int second) {
        int temp = array[first];
        array[first] = array[second];
        array[second] = temp;
    }

}
