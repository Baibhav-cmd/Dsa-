//Alternate elements of an array
package Array;

public class Problem7 {

    public static void main(String[] args) {
    int [] array={1,2,3,4,5,6};
    int length = array.length;
    int [] copy = new int[length];
    for(int i=0;i<array.length;i++){
 
        copy[i]=array[i];
        System.out.println(copy[i]);
    }
    }    
}
