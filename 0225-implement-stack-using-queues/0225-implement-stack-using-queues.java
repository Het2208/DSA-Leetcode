
import java.util.*;

class MyStack {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    // Push element onto stack
    public void push(int x) {

        q2.add(x);

        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }

        Queue<Integer> temp = q1;
        q1 = q2;
        q2 = temp;
    }

    // Remove and return top element
    public int pop() {
        return q1.remove();
    }

    // Return top element
    public int top() {
        return q1.peek();
    }

    // Check whether stack is empty
    public boolean empty() {
        return q1.isEmpty();
    }
}
