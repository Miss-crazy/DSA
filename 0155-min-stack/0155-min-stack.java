class MinStack {
    Stack<Integer> s;
    Stack<Integer> smin;
    public MinStack() {
        s = new Stack<>();
        smin = new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        if(smin.isEmpty() || value<=smin.peek()){
            smin.push(value);
        }
    }
    
    public void pop() {
        int val = s.pop();
        if(val == smin.peek()){
            smin.pop();
        }
    }
    
    public int top() {
        if(!s.isEmpty()){
            return s.peek();
        }return -1;
    }
    
    public int getMin() {
        if(!smin.isEmpty()){
            return smin.peek();
        }return -1;
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */