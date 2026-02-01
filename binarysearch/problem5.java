package binarysearch;

public class problem5 {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 2, 2, 3, 4, 5, 6 };
        int target = 2;
        int first = findFirstNumber(arr, target);
        int last = findLastNumber(arr, target);
        System.out.println("first occurence of number is " + first);
        System.out.println("last occurence of number is " + last);
    }

    static int findFirstNumber(int[] arr, int target) {
    int start = 0, end = arr.length - 1;
    int ans = -1;

    while (start <= end) {
        int mid = start + (end - start) / 2;

        if (arr[mid] == target) {
            ans = mid;
            end = mid - 1;   // move left
        } 
        else if (arr[mid] < target) {
            start = mid + 1;
        } 
        else {
            end = mid - 1;
        }
    }
    return ans;
}


static int findLastNumber(int[] arr, int target) {
    int start = 0, end = arr.length - 1;
    int ans = -1;

    while (start <= end) {
        int mid = start + (end - start) / 2;

        if (arr[mid] == target) {
            ans = mid;
            start = mid + 1;   // move right
        } 
        else if (arr[mid] < target) {
            start = mid + 1;
        } 
        else {
            end = mid - 1;
        }
    }
    return ans;
}

}
