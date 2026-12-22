public class MissingNumber {
    // numbers are taken from 0..N, one is missing; N itself has no index, so it is skipped
    public static int missingNumber(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            int correct = arr[i];                       // value v lives at index v
            if (arr[i] < arr.length && arr[i] != arr[correct]) swap(arr, i, correct);
            else i++;
        }
        // search for the first missing number
        for (int index = 0; index < arr.length; index++) {
            if (arr[index] != index) return index;
        }
        // case 2: every index is right, so N is the missing one
        return arr.length;
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{4, 0, 2, 1}));   // 3
        System.out.println(missingNumber(new int[]{1, 0, 3, 2}));   // 4
        System.out.println(missingNumber(new int[]{3, 0, 1}));      // 2
    }
}
