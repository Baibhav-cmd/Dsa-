package LinearSearch;

public class Problem6 {
    public static void main(String[] args) {
         int[] array = {12, 345, 2, 6, 7896};
        System.out.println("Count of numbers with even digits: " + evenNumber(array));
    }
    static int evenNumber(int [] array){
        int count=0;
        for(int num:array){
            if(even(num)){
                count++;
            }
        }
        return count;
    }
    static Boolean even(int numbers){
        
        String numbeString=String.valueOf(numbers);
        return numbeString.length()%2==0;
    }
}
