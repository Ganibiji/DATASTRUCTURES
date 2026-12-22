public class MountainPeak {
    static int peakIndex(int[] arr) {
        int start = 0, end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) end = mid;      // descending part: mid may be the peak
            else start = mid + 1;                         // ascending part: peak is after mid
        }
        return start;                                     // start == end, the largest element
    }
    public static void main(String[] args) {
        System.out.println(peakIndex(new int[]{0, 1, 0}));
        System.out.println(peakIndex(new int[]{0, 2, 1, 0}));
        System.out.println(peakIndex(new int[]{1, 2, 3, 5, 7, 6, 3, 2}));
    }
}
