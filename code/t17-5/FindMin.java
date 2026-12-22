public class FindMin {
    // assume arr.length != 0
    static int min(int[] arr) {
        int ans = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < ans) ans = arr[i];
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(min(new int[]{18, 12, -7, 3, 14, 28}));   // -7
        System.out.println(min(new int[]{5}));                        // 5
        System.out.println(min(new int[]{-3, -9, -1}));               // -9
    }
}
