public class DynamicQueueDemo {
    static class CircularQueue {
        protected int[] data;
        protected int front = 0, end = 0, size = 0;
        CircularQueue(int cap) { data = new int[cap]; }

        boolean isFull() { return size == data.length; }

        boolean insert(int item) {
            if (isFull()) return false;
            data[end] = item;
            end = (end + 1) % data.length;
            size++;
            return true;
        }
        int remove() {
            if (size == 0) throw new IllegalStateException("Queue is empty");
            int removed = data[front];
            front = (front + 1) % data.length;
            size--;
            return removed;
        }
        void display() {
            StringBuilder s = new StringBuilder();
            for (int k = 0; k < size; k++) s.append(data[(front + k) % data.length]).append(" -> ");
            System.out.println(s.append("END"));
        }
    }

    static class DynamicQueue extends CircularQueue {
        DynamicQueue(int cap) { super(cap); }
        @Override boolean insert(int item) {
            if (isFull()) {
                int[] temp = new int[data.length * 2];
                for (int i = 0; i < data.length; i++) temp[i] = data[(front + i) % data.length];
                front = 0;
                end = data.length;                   // old length: set before replacing data
                data = temp;
            }
            return super.insert(item);
        }
    }

    public static void main(String[] args) {
        DynamicQueue q = new DynamicQueue(5);
        for (int x : new int[]{3, 6, 5, 19, 1}) q.insert(x);
        q.remove();
        q.insert(133);
        q.insert(7);                                 // full, so it grows first
        q.display();
        System.out.println("capacity=" + q.data.length + " front=" + q.front + " end=" + q.end);
    }
}
