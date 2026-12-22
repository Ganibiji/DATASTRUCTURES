import java.util.Arrays;

public class CycleSort {
    // for the numbers 1..N: the value v belongs at index v - 1
    static void cycleSort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i] - 1;
            if (arr[i] != arr[correct]) swap(arr, i, correct);   // put it home, look at what came back
            else i++;                                            // already home (or a duplicate)
        }
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        int[] arr = {3, 5, 2, 1, 4};
        cycleSort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
