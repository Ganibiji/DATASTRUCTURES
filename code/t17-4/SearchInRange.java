public class SearchInRange {
    // search target only in indexes start..end (both inclusive)
    static int linearSearch(int[] arr, int target, int start, int end) {
        if (arr.length == 0) return -1;
        for (int index = start; index <= end; index++) {
            if (arr[index] == target) return index;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {18, 12, -7, 3, 14, 28};
        System.out.println(linearSearch(arr, 3, 1, 4));    // 3
        System.out.println(linearSearch(arr, 18, 1, 4));   // -1: 18 exists but outside the range
        System.out.println(linearSearch(arr, 3456, 1, 4)); // -1
    }
}
