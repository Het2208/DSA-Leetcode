class MyQueue {

    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    // Insert element into queue
    public void push(int x) {
        s1.push(x);
    }

    // Remove and return front element
    public int pop() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    // Return front element
    public int peek() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    // Check whether queue is empty
    public boolean empty() {
        return s1.isEmpty() && s2.isEmpty();
    }
}