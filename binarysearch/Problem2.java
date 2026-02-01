package binarysearch;

public class Problem2 {
    public static void main(String[] args) {
        int[] number = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        int target = 3;
        int search = descedingSearch(number, target);
        System.out.println(search);

    }

    static int descedingSearch(int[] number, int target) {
        int start = 0;
        int end = number.length - 1;
                while (start <= end) {

        int mid = start + (end - start) / 2;

        if (target < number[mid]) {
            start = mid + 1;

        } else if (target > number[mid]) {
            end = mid - 1;

        } else {
            return mid;
        }

    }
    return -1;
}
}