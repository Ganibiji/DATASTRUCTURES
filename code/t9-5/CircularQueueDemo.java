public class CircularQueueDemo {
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

    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        for (int x : new int[]{3, 6, 5, 19, 1}) q.insert(x);
        q.display();
        System.out.println("removed " + q.remove());
        q.insert(133);                               // wraps round to index 0
        q.display();
        System.out.println("front=" + q.front + " end=" + q.end + " full=" + q.isFull());
    }
}
