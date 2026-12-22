// [NOTE] LeetCode 1342: number of steps to reduce a number to zero (even: divide by 2, odd: subtract 1).
public class NumberOfSteps {

    static int numberOfSteps(int num) {
        return helper(num, 0);
    }

    private static int helper(int num, int steps) {
        if (num == 0) {   // [BASE] base condition: stop recursing here
            return steps;                          // [NOTE] the answer travels back unchanged
        }
        if (num % 2 == 0) {
            return helper(num / 2, steps + 1);   // [RECURSE] calls itself on a smaller problem
        }
        return helper(num - 1, steps + 1);   // [RECURSE] calls itself on a smaller problem
    }

    public static void main(String[] args) {
        System.out.println(numberOfSteps(14));     // [NOTE] LeetCode example 1 -> 6
        System.out.println(numberOfSteps(8));      // [NOTE] LeetCode example 2 -> 4
        System.out.println(numberOfSteps(123));    // [NOTE] LeetCode example 3 -> 12
        System.out.println(numberOfSteps(0));
        System.out.println(numberOfSteps(41));     // [NOTE] the trace in the slides: (41,0) ... (0,8)
    }
}
