import java.util.*;

public class QueueUsingStacks {
    // course version: expensive add, cheap remove
    static class CostlyAdd {
        private final Deque<Integer> first = new ArrayDeque<>(), second = new ArrayDeque<>();
        void add(int item) {
            while (!first.isEmpty()) second.push(first.pop());
            first.push(item);
            while (!second.isEmpty()) first.push(second.pop());
        }
        int remove() { return first.pop(); }
        int peek() { return first.peek(); }
    }

    // added: cheap add, remove is O(1) on average
    static class Amortized {
        private final Deque<Integer> in = new ArrayDeque<>(), out = new ArrayDeque<>();
        void add(int item) { in.push(item); }
        int remove() { move(); return out.pop(); }
        int peek() { move(); return out.peek(); }
        private void move() { if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop()); }
    }

    public static void main(String[] args) {
        CostlyAdd a = new CostlyAdd();
        Amortized b = new Amortized();
        for (int i = 1; i <= 5; i++) { a.add(i); b.add(i); }
        System.out.println("costly add : " + a.remove() + " " + a.remove() + " peek=" + a.peek());
        System.out.println("amortized  : " + b.remove() + " " + b.remove() + " peek=" + b.peek());
    }
}
