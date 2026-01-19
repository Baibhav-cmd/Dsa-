// Check if an Array is Sorted

package Array;

public class Problem4 {
    public static void main(String[] args) {
        int [] array = {1, 2, 3,4,5, 6 };
        boolean isSorted = true;
        for(int i=0;i<=array.length;i++){
            for(int j=i+1;j<array.length;j++){
                if(array[i]>array[j]){
                    isSorted=false;
                    break;
                }
                     }
        }
            if (isSorted) 
                    {
         System.out.println("The array is sorted.");
                } 
            else 
                {
            System.out.println("The array is not sorted.");
            }
        
    }
    
}
