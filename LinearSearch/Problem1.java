package LinearSearch;

import java.util.Scanner;

public class Problem1 {

    public static void main(String[] args) {
        
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the number to search:");
        int searcchNumber=in.nextInt();
        int  [] array={110,20,10,22,34,45};
        int index=linearSearch(array,searcchNumber);    
           if (index != -1) {
            System.out.println("Number found at index: " + index + " number is " + searcchNumber);
        } else {
            System.out.println("Number not found");
        }
        
    }
    static int linearSearch(int [] array, int target ){
        for(int i=0;i<array.length;i++){
            if(array[i]==target){
                
                return i;
                
            }
         
        }
        return Integer. MAX_VALUE;
    }
}