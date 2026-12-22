import java.util.Arrays;

public class InsertionSort {
    static void insertion(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {           // i <= N-2
            for (int j = i + 1; j > 0; j--) {                // bubble arr[i+1] back into the sorted left part
                if (arr[j] < arr[j - 1]) swap(arr, j, j - 1);
                else break;                                  // left part is already sorted
            }
        }
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        int[] a = {5, 3, 4, 1, 2};
        insertion(a);
        System.out.println(Arrays.toString(a));
        int[] b = {3, 4, 5, 1, 2};
        insertion(b);
        System.out.println(Arrays.toString(b));
    }
}
