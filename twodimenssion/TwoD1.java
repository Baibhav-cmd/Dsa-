package twodimenssion;

import java.util.Arrays;

public class TwoD1 {
    public static void main(String[] args) {
        int[][] array={{1,2,3,4},{5,6,7,8},{10,11,12,13}};
        int target=13;
        System.out.println(Arrays.toString(search(array, target)));

    }

    static int[] search(int[][] array, int target) {
        int r = 0;
        int c = array.length;

        while (r < array.length && c > 0) {
            if (array[r][c] == target) {
                return new int[] { r, c };
            }
            if (array[r][c] < target) {
                r++;
            } else {
                c--;
            }

        }

        return new int[] { -1, -1 };
    }

}