package cyclicsort;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
public class Problem2 {
    public static void main(String[] args) {

        int[] array = { 4, 3, 2, 7, 8, 3, 2, 1 };
        List<Integer> missing = missingNumber(array);
        missingNumber(array);
        System.out.println(Arrays.toString(array));
        System.out.println(missing);
    }

    static List<Integer> missingNumber(int[] array) {
        int i = 0;
        while (i < array.length) {
            int index = array[i] - 1;
            if (array[i]>0 && array[index] != array[i]) {
                swaap(array, i, index);

            } else {
                i++;
            }


        }
                List<Integer> ans=new ArrayList<>();
            for(int j=0;j<array.length;j++){
            if(array[j]==j+1){
               ans.add(j+1);

            }
            
            }
            return ans;

    }

    static void swaap(int[] array, int num1, int num2) {
        int temp = array[num1];
        array[num1] = array[num2];
        array[num2] = temp;
    }
}
