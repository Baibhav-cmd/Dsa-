package binarysearch;

public class Problem3 {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5, 6, 7, 8, 9 }; // ascending
        int[] arr2 = { 9, 8, 7, 6, 5, 4, 3, 2, 1 }; // descending

        System.out.println(binarySearch(arr1, 8)); 
        System.out.println(binarySearch(arr2, 6)); //

    }

    static int binarySearch(int[] number, int target) {
        int start = 0;
        int end = number.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            Boolean isAcessding = number[start] <= number[end];
            if (target == number[mid]) {
                return mid;

            }
            if (isAcessding) {
                if (target < number[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target < number[mid]) {

                    start = mid + 1;
                } else {
                    end = mid - 1;
                }

            }

        }

        return -1;
    }
}
