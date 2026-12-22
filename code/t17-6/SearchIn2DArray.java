import java.util.Arrays;

public class SearchIn2DArray {
    static int[] search(int[][] arr, int target) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {   // rows may have different lengths
                if (arr[row][col] == target) return new int[]{row, col};
            }
        }
        return new int[]{-1, -1};
    }
    static int max(int[][] arr) {
        int max = Integer.MIN_VALUE;                            // not 0: the values may all be negative
        for (int[] ints : arr) {
            for (int element : ints) {
                if (element > max) max = element;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[][] arr = {{23, 4, 1}, {18, 12, 3, 9}, {78, 99, 34, 56}, {18, 12}};
        System.out.println(Arrays.toString(search(arr, 34)));
        System.out.println(Arrays.toString(search(arr, 56)));
        System.out.println(Arrays.toString(search(arr, 1000)));
        System.out.println(max(arr));
        System.out.println(max(new int[][]{{-5, -2}, {-9}}));
        System.out.println(Integer.MIN_VALUE);
    }
}
