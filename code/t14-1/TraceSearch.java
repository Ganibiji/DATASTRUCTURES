public class TraceSearch {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 9, 11, 12, 14, 20, 36, 48};
        for (int target : new int[]{36, 12, 5}) {
            System.out.println("target " + target);
            int s = 0, e = arr.length - 1;
            boolean found = false;
            while (s <= e) {
                int m = s + (e - s) / 2;
                System.out.println("  s=" + s + " e=" + e + " m=" + m + " arr[m]=" + arr[m]);
                if (arr[m] == target) {
                    System.out.println("  found at index " + m);
                    found = true;
                    break;
                }
                if (target > arr[m]) s = m + 1;
                else e = m - 1;
            }
            if (!found) System.out.println("  s > e, not found");
        }
    }
}
