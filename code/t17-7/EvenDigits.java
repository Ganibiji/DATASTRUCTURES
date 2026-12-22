public class EvenDigits {
    static int findNumbers(int[] nums) {
        int count = 0;
        for (int num : nums) {
            if (even(num)) count++;
        }
        return count;
    }
    static boolean even(int num) {
        int numberOfDigits = digits(num);
        return numberOfDigits % 2 == 0;
    }
    // count digits by dividing by 10
    static int digits(int num) {
        if (num < 0) num = num * -1;
        if (num == 0) return 1;
        int count = 0;
        while (num > 0) {
            count++;
            num = num / 10;     // num /= 10
        }
        return count;
    }
    // same thing with a formula: floor(log10(n)) + 1
    static int digits2(int num) {
        if (num < 0) num = num * -1;
        if (num == 0) return 1;
        return (int) (Math.log10(num)) + 1;
    }
    public static void main(String[] args) {
        int[] nums = {12, 345, 2, 6, 7896};
        System.out.println(findNumbers(nums));                  // 2
        System.out.println(findNumbers(new int[]{555, 901, 482, 1771}));   // 1
        System.out.println(digits(54637) + " " + digits2(54637));
        System.out.println(digits(0) + " " + digits2(-120));
    }
}
