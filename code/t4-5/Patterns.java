// [RECURSE] Printing patterns with recursion: r = rows left, c = column index in the current row.
public class Patterns {

    // [NOTE] Course: inverted triangle  ****  /  ***  /  **  /  *
    static void triangle(int r, int c) {
        if (r == 0) {   // [BASE] base condition: stop recursing here
            return;
        }
        if (c < r) {
            System.out.print("*");   // [WORK] work done at this level
            triangle(r, c + 1);          // [RECURSE] same row, next column
        } else {
            System.out.println();        // [BASE] row finished
            triangle(r - 1, 0);          // [RECURSE] next (shorter) row
        }
    }

    // [RECURSE] Course idea: normal triangle  *  /  **  /  ***  /  ****  - print AFTER the recursive call.
    static void triangle2(int r, int c) {
        if (r == 0) {   // [BASE] base condition: stop recursing here
            return;
        }
        if (c < r) {
            triangle2(r, c + 1);   // [RECURSE] calls itself on a smaller problem
            System.out.print("*");       // [OUT] printed while the stack unwinds
        } else {
            triangle2(r - 1, 0);         // [OUT] all shorter rows are completely printed when this returns
            if (r > 1) {
                System.out.println();    // [NOTE] so end that shorter row's line (the last row's newline is added by the caller)
            }
        }
    }

    public static void main(String[] args) {
        triangle(4, 0);
        System.out.println("-----");
        triangle2(4, 0);
        System.out.println();            // [NOTE] newline after the final row
        System.out.println("-----");
        triangle(0, 0);                  // [OUT] edge: nothing printed
        System.out.println("(r = 0 prints nothing)");
    }
}
