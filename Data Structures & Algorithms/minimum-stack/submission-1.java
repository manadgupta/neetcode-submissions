class MinStack {
    Stack<Long> st = new Stack<>();
    long min;

    public MinStack() {}

    public void push(int value) {
        long v = value;
        if (st.isEmpty()) {
            st.push(v);
            min = v;
        } else if (v >= min) {
            st.push(v);
        } else {
            st.push(2 * v - min);
            min = v;
        }
    }

    public void pop() {
        if (st.isEmpty()) return;
        long val = st.pop();
        if (val < min) {
            min = 2 * min - val;
        }
    }

    public int top() {
        long p = st.peek();
        return (int) (p >= min ? p : min);
    }

    public int getMin() {
        return (int) min;
    }
}