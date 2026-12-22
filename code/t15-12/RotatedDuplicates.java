public class RotatedDuplicates {
    static int findPivotWithDuplicates(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid + 1]) return mid;
            if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;
            if (arr[mid] == arr[start] && arr[mid] == arr[end]) {
                // cannot decide a side: skip the duplicates, but first check start and end
                if (arr[start] > arr[start + 1]) return start;
                start++;
                if (arr[end] < arr[end - 1]) return end - 1;
                end--;
            } else if (arr[start] < arr[mid] || (arr[start] == arr[mid] && arr[mid] > arr[end])) {
                start = mid + 1;       // left side sorted, pivot is on the right
            } else {
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(findPivotWithDuplicates(new int[]{2, 9, 2, 2, 2}));
        System.out.println(findPivotWithDuplicates(new int[]{2, 2, 2, 2, 9}));
        System.out.println(findPivotWithDuplicates(new int[]{4, 5, 6, 7, 0, 1, 2}));
        System.out.println(findPivotWithDuplicates(new int[]{3, 3, 3, 1, 2, 3}));
        System.out.println(findPivotWithDuplicates(new int[]{1, 2, 3, 4}));
    }
}
