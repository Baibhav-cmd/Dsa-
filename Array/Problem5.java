//Reverse an array and print the reversed array.
package Array;

public class Problem5 {
    public static void main(String[] args) {
        int [] array = {1, 2, 3,4,5, 6 };
        int [] reversedArray = new int[array.length];
        for(int i=array.length-1;i>=0;i--){
            reversedArray[array.length-1-i]=array[i];
        }
        for(int reversed:reversedArray){
            System.out.println(reversed);
        }

    }
}
