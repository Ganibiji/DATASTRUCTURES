public class LinearSearch {
    // return the index, or -1
    static int linearSearch(int[] arr, int target) {
        if (arr.length == 0) return -1;
        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == target) return index;
        }
        return -1;   // none of the returns above ran: not found
    }
    // return the element itself (-1 if absent)
    static int linearSearch2(int[] arr, int target) {
        if (arr.length == 0) return -1;
        for (int index = 0; index < arr.length; index++) {
            int element = arr[index];
            if (element == target) return element;
        }
        return -1;
    }
    // return true or false (for-each: no index available)
    static boolean linearSearch3(int[] arr, int target) {
        if (arr.length == 0) return false;
        for (int element : arr) {
            if (element == target) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] nums = {23, 45, 1, 2, 8, 19, -3, 16, -11, 28};
        System.out.println(linearSearch(nums, 19));
        System.out.println(linearSearch2(nums, 19));
        System.out.println(linearSearch3(nums, 19));
        System.out.println(linearSearch(nums, 100));
        System.out.println(linearSearch3(nums, 100));
    }
}
