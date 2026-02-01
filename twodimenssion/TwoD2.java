package twodimenssion;

public class TwoD2 {
    public static void main(String[] args) {

    }

    static int[] binarySearch(int[][] arrays, int row, int cStart, int cEnd, int target) {
        while (cStart <= cEnd) {
            int mid = cStart + (cEnd - cStart) / 2;
            if (arrays[cStart][mid] == target) {
                return new int[] { cStart, mid };

            }

            if (arrays[cStart][mid] < target) {
                cStart = mid + 1;
            } else {
                cEnd = mid - 1;
            }

        }

        return new int[] { -1, -1 };
    }

    static int[] search(int[][] array, int target) {

        int row = array.length;
        int column = array[0].length;

        int rowstart = 0;
        int rowEnd = row - 1;
        int Cmid = column / 2;
        if (row == 1) {
            return binarySearch(array, 0, 0, column - 1, target);

        }

        while (rowstart < (rowEnd - 1)) {
            int middle = rowstart + (rowEnd - rowstart) / 2;
            if (array[middle][Cmid] == target) {
                return new int[] { middle, Cmid };

            }
            if (array[middle][Cmid] < target) {
                rowstart = middle;
            } else {
                rowEnd = middle;
            }

        }
        if (array[rowstart][Cmid] == target) {
            return new int[] { rowstart, Cmid };
        }
        if (array[rowstart+1][Cmid] == target) {
            return new int[] { rowstart+1, Cmid };
        }


        return new int[] { -1, -1 };
    }
}
