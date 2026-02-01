package cyclicsort;

public class Problem1 {

    public static void main(String[] args) {
        int[] array = {1, 4,  3, 0};
        System.out.println("Missing Number: " + missingNumber(array));
    }

    static int missingNumber(int[] array) {
        int i = 0;

        // Cyclic sort
        while (i < array.length) {
            int correctIndex = array[i];

            if (array[i] < array.length && array[i] != array[correctIndex]) {
                swap(array, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find missing number
        for (int index = 0; index < array.length; index++) {
            if (array[index] != index) {
                return index;
            }
        }

        // If all numbers are correct
        return array.length;
    }

    static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
