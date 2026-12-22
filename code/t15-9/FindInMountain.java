public class FindInMountain {
    static int peak(int[] arr) {
        int s = 0, e = arr.length - 1;
        while (s < e) {
            int m = s + (e - s) / 2;
            if (arr[m] > arr[m + 1]) e = m; else s = m + 1;
        }
        return s;
    }
    static int orderAgnosticBS(int[] arr, int target, int start, int end) {
        boolean isAsc = arr[start] < arr[end];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) return mid;
            if (isAsc) {
                if (target < arr[mid]) end = mid - 1; else start = mid + 1;
            } else {
                if (target > arr[mid]) end = mid - 1; else start = mid + 1;
            }
        }
        return -1;
    }
    static int search(int[] arr, int target) {
        int p = peak(arr);
        int firstTry = orderAgnosticBS(arr, target, 0, p);          // ascending half
        if (firstTry != -1) return firstTry;
        return orderAgnosticBS(arr, target, p + 1, arr.length - 1); // descending half
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 3, 1};
        System.out.println(search(arr, 3));
        System.out.println(search(arr, 1));
        System.out.println(search(arr, 9));
    }
}
