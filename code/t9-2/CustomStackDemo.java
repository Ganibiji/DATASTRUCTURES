public class CustomStackDemo {
    static class Stack {
        private final int[] data;
        private int ptr = -1;                       // index of the top item
        Stack(int size) { data = new int[size]; }

        boolean push(int item) {
            if (ptr == data.length - 1) return false;
            data[++ptr] = item;
            return true;
        }
        int pop() {
            if (ptr == -1) throw new IllegalStateException("Cannot pop from an empty stack");
            return data[ptr--];
        }
        int peek() {
            if (ptr == -1) throw new IllegalStateException("Cannot peek into an empty stack");
            return data[ptr];
        }
    }

    public static void main(String[] args) {
        Stack s = new Stack(5);
        for (int x : new int[]{34, 45, 2, 9, 18}) s.push(x);
        System.out.println("push on full: " + s.push(89));
        System.out.println("peek        : " + s.peek());
        for (int i = 0; i < 5; i++) System.out.print(s.pop() + " ");
        System.out.println();
        try { s.pop(); } catch (IllegalStateException e) { System.out.println(e.getMessage()); }
    }
}
