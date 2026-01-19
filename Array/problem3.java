// Leaders in an array

package Array;

public class problem3 {
    public static void main(String[] args) {
        int [] array={16,17,4,3,5,2};
        for(int i=0;i<array.length;i++){
            boolean flag=true;
            for(int j=i+1;j<array.length;j++){
                if(array[i]<=array[j]){
                    flag=false;
                    break;
                }
            }
            if(flag==true){
                System.out.println(array[i]);
            }
        }

    }
    
}
