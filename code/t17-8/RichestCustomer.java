public class RichestCustomer {
    public static int maximumWealth(int[][] accounts) {
        // person = row, account = col
        int ans = Integer.MIN_VALUE;
        for (int[] ints : accounts) {
            // when you start a new row, start a new sum for that person
            int sum = 0;
            for (int anInt : ints) {
                sum += anInt;
            }
            // now we have the sum of the accounts of this person; compare with the overall answer
            if (sum > ans) ans = sum;
        }
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(maximumWealth(new int[][]{{1, 2, 3}, {3, 2, 1}}));          // 6
        System.out.println(maximumWealth(new int[][]{{1, 5}, {7, 3}, {3, 5}}));        // 10
        System.out.println(maximumWealth(new int[][]{{2, 8, 7}, {7, 1, 3}, {1, 9, 5}}));// 17
    }
}
