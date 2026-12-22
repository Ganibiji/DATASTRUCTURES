import java.util.*;

public class BuiltInStackQueue {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();
        for (int x : new int[]{34, 45, 2, 9, 18}) stack.push(x);
        System.out.println("stack pop   : " + stack.pop() + ", " + stack.pop());

        Queue<Integer> queue = new LinkedList<>();
        for (int x : new int[]{3, 6, 5, 19, 1}) queue.add(x);
        System.out.println("queue remove: " + queue.remove() + ", " + queue.remove());

        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(89);
        deque.addLast(78);
        deque.addFirst(1);
        System.out.println("deque       : " + deque + " removeFirst=" + deque.removeFirst() + " removeLast=" + deque.removeLast());
    }
}
