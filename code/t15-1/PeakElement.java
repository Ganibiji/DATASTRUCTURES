public class PeakElement {
    static int findPeakElement(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] > arr[mid + 1]) {
                end = mid;            // falling: mid may be the peak
            } else {
                start = mid + 1;      // rising: the peak is to the right
            }
        }
        return start;                 // start == end
    }

    public static void main(String[] args) {
        System.out.println(findPeakElement(new int[]{1, 2, 3, 1}));
        System.out.println(findPeakElement(new int[]{0, 2, 5, 9, 7, 4, 1}));
    }
}
