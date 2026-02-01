package cyclicsort;

import java.util.Arrays;

public class Cyclic1 {
 
    public static void main(String[] args) {
        int[] array={2,4,5,3,1};
        cylic(array);
        System.out.println(Arrays.toString(array));
    }
    static void cylic(int[] array){
int i=0;
        while (i<array.length) 
        {
         int  index=array[i]-1;
            if(array[index]!=array[i]){
            swaap(array,i,index);
            }
            else{
                i++;
            }
            }

        }



       static void swaap(int[] array,int num1, int num2){
        int temp=array[num1];
        array[num1]=array[num2];
        array[num2]=temp;
    }
}
