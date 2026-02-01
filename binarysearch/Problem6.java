package binarysearch;

public class Problem6 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 3, 2, 1};
        System.out.println(mountainPeak(arr));
    }

    static int mountainPeak(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] > arr[mid + 1]) {
                // descending part → peak on left
                end = mid;
                 
            } else {
                // ascending part → peak on right
                start = mid + 1;
            }
        }

        // start == end → peak index
        return start;
    }
}
