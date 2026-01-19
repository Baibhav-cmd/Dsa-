package LinearSearch;

public class Problem5 {

    public static void main(String[] args) {
            int[][] myNumbers = { {1, 4, 2}, {3, 6, 8}, {9, 5, 7} };
        int searchValue = 5;

        int indices[]=searchTwoD(myNumbers, searchValue);

        if (indices[0] != -1) {
            System.out.println("Value " + searchValue + " found at row index: " + indices[0] + ", column index: " + indices[1]);
        } else {
            System.out.println("Value " + searchValue + " not found in the array.");
        }
    }
    static int[] searchTwoD(int [][] array, int target){
        int row=array.length;
        int col=array[0].length;
        if(row*col==0){
            return new int[] {-1,-1};
        }
        for(int i=0;i<row;i++){
            for (int j=0;j<array[i].length;j++){
if(array[i][j]==target){
    return new int []{i,j};
}
            }
        }
        return new int[] {-1,-1};
    }
}