public class OrderAgnosticBS {
    static int orderAgnosticBS(int[] arr, int target) {
        if (arr.length == 0) return -1;            // added guard
        int start = 0;
        int end = arr.length - 1;
        boolean isAsc = arr[start] < arr[end];
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (arr[mid] == target) return mid;
            if (isAsc) {
                if (target < arr[mid]) end = mid - 1;
                else start = mid + 1;
            } else {
                if (target > arr[mid]) end = mid - 1;
                else start = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] up = {-18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89};
        int[] down = {90, 75, 18, 12, 6, 4, 3, 1};
        System.out.println(orderAgnosticBS(up, 22));
        System.out.println(orderAgnosticBS(down, 75));
        System.out.println(orderAgnosticBS(new int[]{}, 1));
    }
}
