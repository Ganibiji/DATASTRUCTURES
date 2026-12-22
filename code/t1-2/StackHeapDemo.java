import java.util.Arrays;

// [NOTE] Demonstrates that variables hold REFERENCES to objects on the heap.
public class StackHeapDemo {

    static void changeFirst(int[] arr) {
        arr[0] = 99;              // [NOTE] modifies the object that the caller also points to
    }

    static void reassign(int[] arr) {
        arr = new int[]{7, 7, 7}; // [NOTE] only the local reference now points to a NEW object
    }

    public static void main(String[] args) {
        // [NOTE] Primitive: the value itself lives in the stack frame.
        int x = 10;
        int y = x;
        y = 20;
        System.out.println("x = " + x + ", y = " + y);

        // [NOTE] Reference: 'a' and 'b' are two names for ONE array object on the heap.
        int[] a = {1, 3, 5, 9};
        int[] b = a;
        a[0] = 99;
        System.out.println("a = " + Arrays.toString(a));
        System.out.println("b = " + Arrays.toString(b));
        System.out.println("same object? " + (a == b));

        // [NOTE] Passing an array to a method passes a copy of the reference.
        changeFirst(a);
        System.out.println("after changeFirst: " + Arrays.toString(a));
        reassign(a);
        System.out.println("after reassign   : " + Arrays.toString(a));

        // [NOTE] Strings are immutable: "changing" one creates a new object.
        String name = "Kunal";
        String alias = name;
        name = name + "!";
        System.out.println("name = " + name + ", alias = " + alias);
    }
}
