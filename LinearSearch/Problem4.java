package LinearSearch;

public class Problem4 {
    public static void main(String[] args) {
        int min=0;
        int [] array={10,2,1,3,5,6};
        int minimum=findMimum(array, min);
        System.out.println("Minimum value in the array is: " + minimum);

    }
    static int findMimum(int [] array,int temp){
if(array.length==0){
        return -1;
}
       temp=array[0];
        for(int i=1;i<array.length;i++){
            if(array[i]<temp){
                temp=array[i];
            }
        }
        return temp;

    }
}
