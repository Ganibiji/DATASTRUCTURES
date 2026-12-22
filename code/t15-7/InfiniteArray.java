public class InfiniteArray {
    static int ans(int[] arr, int target) {
        int start = 0, end = 1;                       // a box of size 2
        while (end < arr.length && target > arr[end]) {   // added bounds check (a real array is finite)
            int newStart = end + 1;
            end = end + (end - start + 1) * 2;        // double the box
            start = newStart;
        }
        return binarySearch(arr, target, start, Math.min(end, arr.length - 1));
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
    public static void main(String[] args) {
        int[] arr = {3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170};
        System.out.println(ans(arr, 10));
        System.out.println(ans(arr, 170));
        System.out.println(ans(arr, 4));
    }
}
