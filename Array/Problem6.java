// av
package Array;

public class Problem6 {
    public static void main(String[] args) {

        int[] array = { 10, 20, 30, 40, 44, 59 };
        int length = array.length;
        int sum = 0;
        double avg = 0;
        for (int i = 0; i < array.length; i++) {
            sum = sum + array[i];
        }
        avg = sum / length;
        System.out.println("Sum of array elements is: " + sum);
        System.out.println("Average of array elements is: " + avg);

    }
}
