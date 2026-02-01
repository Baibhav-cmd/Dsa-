package binarysearch;

import java.util.Scanner;

public class Problem1 {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.println("enter the number you want to search");
        int target = in.nextInt();

        int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int search = binarySearch(array, target);
        System.out.println("the index of target number is " + search + ": number=" + target);

    }

    // return index og target array
    // if not found return -1

    static int binarySearch(int [] number,int target){
        int start=0;
        int end=number.length-1;
        while(start<=end){
            int middle=start+(end-start)/2;

            if(target<number[middle]){
                end=middle-1;
            }
            else if(target>number[middle]){
                start=middle+1;

            }
            else{
                return middle;



        }
    }
    return -1;
}
}