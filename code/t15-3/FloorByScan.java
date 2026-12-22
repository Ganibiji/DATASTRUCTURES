public class FloorByScan {
    // slow but obvious version, useful for checking the binary search
    static int floorIndex(int[] arr, int target) {
        int ans = -1;
        for (int i = 0; i < arr.length && arr[i] <= target; i++) ans = i;
        return ans;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        System.out.println(arr[floorIndex(arr, 15)]);
        System.out.println(floorIndex(arr, 1));
    }
}
