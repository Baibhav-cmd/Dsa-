package binarysearch;

public class Problem4 {
    public static void main(String[] args) {
        int[] array = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 6;
        // System.out.println(cellingNumber(array, target)));
        int index = cellingNumber(array, target);
        System.out.println("the celling number index is " + index + " and the celling number is " + array[index]);
    }

    static int cellingNumber(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        if (target < arr[end]) {
            return -1;
        }
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target == arr[mid]) {
                return mid;
            }
            // checking that array is sorting in acessding order
            if (arr[start] <= arr[end]) {
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
                // checkint array is descending
                // if(arr[start]>=arr[end]){
                // if(target<arr[mid]){
                // start=mid+1;
                // }
                // else{
                // end=end-1;
                // }
                // }

            }

        }

        return start;
    }

}
