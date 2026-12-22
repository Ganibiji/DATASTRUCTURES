public class CeilingFloor {
    // index of the smallest value >= target, or -1 if there is none
    static int ceiling(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) end = mid - 1;
            else if (target > arr[mid]) start = mid + 1;
            else return mid;
        }
        return start == arr.length ? -1 : start;   // added check
    }

    // index of the greatest value <= target, or -1 if there is none
    static int floor(int[] arr, int target) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target < arr[mid]) end = mid - 1;
            else if (target > arr[mid]) start = mid + 1;
            else return mid;
        }
        return end;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        for (int t : new int[]{1, 4, 9, 15, 19}) {
            System.out.println("target " + t + ": ceiling index " + ceiling(arr, t)
                    + ", floor index " + floor(arr, t));
        }
    }
}
