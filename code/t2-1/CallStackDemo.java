// [NOTE] Shows the call stack: each call is pushed, and returns happen in reverse (LIFO) order.
public class CallStackDemo {

    static int depth = 0;                       // [OUT] how many frames are currently "open" (for printing only)

    static void indent() { for (int i = 0; i < depth; i++) System.out.print("  "); }

    static void print1(int n) {
        depth++; indent(); System.out.println("enter print1, n=" + n);
        print2(2);                               // [BASE] print1 is NOT finished yet; it waits on the stack
        indent(); System.out.println("exit  print1");
        depth--;
    }
    static void print2(int n) {
        depth++; indent(); System.out.println("enter print2, n=" + n);
        print3(3);
        indent(); System.out.println("exit  print2");
        depth--;
    }
    static void print3(int n) {
        depth++; indent(); System.out.println("enter print3, n=" + n);
        print4(4);
        indent(); System.out.println("exit  print3");
        depth--;
    }
    static void print4(int n) {
        depth++; indent(); System.out.println("enter print4, n=" + n);
        print5(5);
        indent(); System.out.println("exit  print4");
        depth--;
    }
    static void print5(int n) {
        depth++; indent(); System.out.println("enter print5, n=" + n);   // [NOTE] the top of the stack
        indent(); System.out.println("print5 finishes first");
        depth--;
    }

    public static void main(String[] args) {
        System.out.println("main starts");
        print1(1);                               // [OUT] stack: main -> print1 -> ... -> print5
        System.out.println("main ends, stack is empty again");
    }
}
