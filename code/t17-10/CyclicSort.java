import java.util.Arrays;

public class CyclicSort {
    static int swaps = 0, steps = 0;
    static void sort(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            steps++;
            int correct = arr[i] - 1;
            if (arr[i] != arr[correct]) { swap(arr, i, correct); swaps++; }
            else i++;
        }
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        int[][] tests = {{3, 5, 2, 1, 4}, {5, 4, 3, 2, 1}, {1, 2, 3, 4, 5}};
        for (int[] arr : tests) {
            swaps = 0; steps = 0;
            sort(arr);
            System.out.println(Arrays.toString(arr) + " swaps=" + swaps + " loop steps=" + steps + " (N=" + arr.length + ")");
        }
    }
}
