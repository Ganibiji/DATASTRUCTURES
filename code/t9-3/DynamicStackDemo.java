import java.util.Arrays;

public class DynamicStackDemo {
    static class Stack {
        protected int[] data;
        protected int ptr = -1;
        Stack(int size) { data = new int[size]; }
        boolean isFull() { return ptr == data.length - 1; }
        boolean push(int item) { if (isFull()) return false; data[++ptr] = item; return true; }
        int pop() { return data[ptr--]; }
    }

    static class DynamicStack extends Stack {
        DynamicStack(int size) { super(size); }
        @Override boolean push(int item) {
            if (isFull()) data = Arrays.copyOf(data, data.length * 2);
            return super.push(item);
        }
    }

    public static void main(String[] args) {
        Stack s = new DynamicStack(5);
        for (int x : new int[]{34, 45, 2, 9, 18, 89}) s.push(x);
        System.out.println("capacity: " + s.data.length);
        System.out.println("top     : " + s.pop());
    }
}
