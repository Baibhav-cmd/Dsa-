package insertionsort;

import java.util.Arrays;

public class Inser1 {
    public static void main(String[] args) {
    
        int [] array={5,4,2,1,3};
        insertSort(array);
        System.out.println(Arrays.toString(array));

    }
 static void insertSort(int [] array){

    for(int i=0;i<array.length-1;i++){
        for(int j =i+1;j>0;j--){
            if(array[j]<array[j-1]){
                swap(array, j, j-1);

            }
            else{
                break;
            }
            
        }
    }


 
}
static void swap(int[] array,int first ,int second) {
    int temp=0;

    temp=array[first];
    array[first]=array[second];
    array [second]=temp;


}  
}
