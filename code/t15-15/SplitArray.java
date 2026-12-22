public class SplitArray {
    static int splitArray(int[] nums, int m) {
        int start = 0, end = 0;
        for (int n : nums) {
            start = Math.max(start, n);   // smallest possible answer: the biggest single item
            end += n;                     // largest possible answer: everything in one piece
        }
        while (start < end) {
            int mid = start + (end - start) / 2;
            int sum = 0, pieces = 1;
            for (int num : nums) {
                if (sum + num > mid) { sum = num; pieces++; }   // start a new subarray
                else sum += num;
            }
            if (pieces > m) start = mid + 1;   // too many pieces: allow a bigger max sum
            else end = mid;                    // fits: try a smaller max sum
        }
        return end;                            // start == end
    }
    public static void main(String[] args) {
        System.out.println(splitArray(new int[]{7, 2, 5, 10, 8}, 2));   // 18
        System.out.println(splitArray(new int[]{1, 2, 3, 4, 5}, 2));    // 9
        System.out.println(splitArray(new int[]{3, 4, 1, 2}, 4));       // 4
        System.out.println(splitArray(new int[]{3, 4, 1, 2}, 1));       // 10
    }
}
