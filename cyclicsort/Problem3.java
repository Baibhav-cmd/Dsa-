// find the duplicate number 

package cyclicsort;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Problem3 {
    public static void main(String[] args) {
         int[] array = { 4, 3, 2, 7, 8, 3, 2, 1 };
         List<Integer> duplicate=cysleSort(array);
         cysleSort(array);
          System.out.println(Arrays.toString(array));
         System.out.println(duplicate);

    }
    static List<Integer> cysleSort(int [] array){
        int i=0;
        while (i<array.length) {
            int index=array[i]-1;
            if( array[i]>0 && array[i]!=array[index]){
                swap(array, i, index);
            }
            else{
                i++;
            }
            
        }
        List<Integer> ans=new ArrayList<>();
        for( int k=0;k<array.length;k++){
            for(int j=k+1;j<array.length;j++){
                if (array[k]==array[j]) {
                    ans.add(array[j]);
                }

                else{
                    System.out.println("no duplicate is found in this sorted arrayy");
                }
            }
        }
        return ans;

    
    }


    // for swappping
    static void swap(int[] array,int num1,int num2){
        int temp=array[num1];
        array[num1]=array[num2];
        array[num2]=temp;
    }
}
