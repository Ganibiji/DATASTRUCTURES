import java.util.ArrayList;
import java.util.List;

// [NOTE] The SAME task (sum of squares of the even numbers) in three paradigms.
public class Paradigms {

    // [NOTE] 1) Procedural: a step-by-step list of instructions that mutates a variable.
    static int proceduralStyle(int[] nums) {
        int total = 0;
        for (int n : nums) {
            if (n % 2 == 0) {
                total += n * n;
            }
        }
        return total;
    }

    // [NOTE] 2) Functional: no variable is modified; each step produces a new value.
    static int functionalStyle(int[] nums) {
        return java.util.Arrays.stream(nums)
                .filter(n -> n % 2 == 0)   // [NOTE] keep evens
                .map(n -> n * n)           // [NOTE] square them
                .sum();                    // [NOTE] combine
    }

    // [NOTE] 3) Object oriented: data + behaviour live together in an object.
    static class SquareSummer {
        private final List<Integer> data = new ArrayList<>();
        void add(int n) { data.add(n); }
        int sumOfEvenSquares() {
            int total = 0;
            for (int n : data) if (n % 2 == 0) total += n * n;
            return total;
        }
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6};
        System.out.println("Procedural : " + proceduralStyle(nums));
        System.out.println("Functional : " + functionalStyle(nums));

        SquareSummer s = new SquareSummer();
        for (int n : nums) s.add(n);
        System.out.println("Object-Oriented: " + s.sumOfEvenSquares());

        // [NOTE] Static typing: the type of 'a' is fixed at compile time.
        int a = 10;
        // [TIP] a = "Kunal";   // <- compile-time error: incompatible types (String cannot be converted to int)
        System.out.println("a = " + a);
    }
}
