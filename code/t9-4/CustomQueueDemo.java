public class CustomQueueDemo {
    static class Queue {
        private final int[] data;
        private int end = 0;                         // number of items; next free slot
        Queue(int size) { data = new int[size]; }

        boolean insert(int item) {
            if (end == data.length) return false;
            data[end++] = item;
            return true;
        }
        int remove() {
            if (end == 0) throw new IllegalStateException("Queue is empty");
            int removed = data[0];
            for (int i = 1; i < end; i++) data[i - 1] = data[i];   // shift left: O(n)
            end--;
            return removed;
        }
        void display() {
            for (int i = 0; i < end; i++) System.out.print(data[i] + " ");
            System.out.println("END");
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue(5);
        for (int x : new int[]{3, 6, 5, 19, 1}) q.insert(x);
        q.display();
        System.out.println(q.remove());
        q.display();
    }
}
