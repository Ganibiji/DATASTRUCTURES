public class BinarySearch {
    // return the index, or -1 if the target does not exist
    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;   // cannot overflow
            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {-18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89};
        System.out.println(binarySearch(arr, 22));
        System.out.println(binarySearch(arr, 5));
        int start = 1_500_000_000, end = 2_000_000_000;
        System.out.println("(start + end) / 2       = " + (start + end) / 2);
        System.out.println("start + (end - start)/2 = " + (start + (end - start) / 2));
    }
}
