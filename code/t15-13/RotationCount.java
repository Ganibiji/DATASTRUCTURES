public class RotationCount {
    static int countRotations(int[] arr) {
        int pivot = findPivot(arr);
        return pivot + 1;          // pivot = index of the largest; -1 gives 0 rotations
    }
    static int findPivot(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (mid < end && arr[mid] > arr[mid + 1]) return mid;
            if (mid > start && arr[mid] < arr[mid - 1]) return mid - 1;
            if (arr[mid] <= arr[start]) end = mid - 1; else start = mid + 1;
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println(countRotations(new int[]{4, 5, 6, 7, 0, 1, 2}));   // 4
        System.out.println(countRotations(new int[]{15, 18, 2, 3, 6, 12}));   // 2
        System.out.println(countRotations(new int[]{1, 2, 3, 4}));            // 0
    }
}
