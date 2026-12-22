public class CeilingTrace {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 9, 14, 16, 18};
        int target = 15;
        int s = 0, e = arr.length - 1;
        while (s <= e) {
            int m = s + (e - s) / 2;
            System.out.println("s=" + s + " e=" + e + " m=" + m + " arr[m]=" + arr[m]);
            if (target < arr[m]) e = m - 1;
            else if (target > arr[m]) s = m + 1;
            else break;
        }
        System.out.println("loop ended: e=" + e + " s=" + s);
        System.out.println("ceiling = " + arr[s] + ", floor = " + arr[e]);
    }
}
