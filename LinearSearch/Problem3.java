package LinearSearch;

import java.util.Scanner;

public class Problem3 {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println("Enter the number to search:");
        int searchNumber=in.nextInt();      
        System.out.println("enter the start index:");
        int startIndex=in.nextInt();
        System.out.println("enter the end index:");
        int endIndex=in.nextInt();
        int [] array={110,20,10,22,34,45,199,200,3444,4555};
        int index=findInRange(array,searchNumber,startIndex,endIndex);
        if (index != -1) {
            System.out.println("Number found at index: " + index + " number is " + searchNumber);
        } else {
            System.out.println("Number not found");
        }        
    }
    static int findInRange(int[] array,int index,int start,int end){
        if (array.length==0) {
            return -1;
            
        }
        
        for(int i=start;i<=end;i++){
            if(array[i]==index){
                return i;
            }
        }
        return -1;
    }
    
}
