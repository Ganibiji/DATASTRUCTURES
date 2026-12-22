import java.util.Arrays;

public class RotatedSearch {
    static int search(int[] nums, int target) {
        int pivot = findPivot(nums);
        if (pivot == -1) return binarySearch(nums, target, 0, nums.length - 1);   // not rotated
        if (nums[pivot] == target) return pivot;
        if (target >= nums[0]) return binarySearch(nums, target, 0, pivot - 1);
        return binarySearch(nums, target, pivot + 1, nums.length - 1);
    }
    static int binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) end = mid - 1;
            else if (target > arr[mid]) start = mid + 1;
            else return mid;
        }
        return -1;
    }
    // pivot = index of the largest element; works for distinct values
    static int findPivot(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid + 1]) return mid;        // case 1
            if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;  // case 2
            if (arr[mid] <= arr[start]) end = mid - 1;                   // case 3
            else start = mid + 1;                                        // case 4
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 7, 0, 1, 2};
        System.out.println("pivot index = " + findPivot(arr));
        for (int t : new int[]{0, 5, 2, 3}) System.out.println(t + " -> " + search(arr, t));
        System.out.println(search(new int[]{1, 2, 3, 4}, 3) + " (not rotated)");
        System.out.println(Arrays.toString(arr));
    }
}
