public class FindDuplicate {
    // n + 1 numbers in 1..n, exactly one value repeated (it may repeat many times)
    public static int findDuplicate(int[] arr) {
        int i = 0;
        while (i < arr.length) {
            if (arr[i] != i + 1) {
                int correct = arr[i] - 1;
                if (arr[i] != arr[correct]) swap(arr, i, correct);
                else return arr[i];          // its home is taken by the same value: duplicate
            } else {
                i++;
            }
        }
        return -1;
    }
    static void swap(int[] arr, int first, int second) {
        int temp = arr[first];
        arr[first] = arr[second];
        arr[second] = temp;
    }
    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1, 3, 4, 2, 2}));   // 2
        System.out.println(findDuplicate(new int[]{3, 1, 3, 4, 2}));   // 3
        System.out.println(findDuplicate(new int[]{2, 2, 2, 2, 2}));   // 2
    }
}
