class MinStack {
    Stack<Integer> stack;
    Stack<Integer> minTopStack;
    public MinStack() {
        stack = new Stack<>();
        minTopStack = new Stack<>();
    }
    
    public void push(int val) {
        stack.push(val);
        if(minTopStack.isEmpty()){
            minTopStack.push(val);
            return;
        }
        minTopStack.push(Math.min(val, minTopStack.peek()));
    }
    
    public void pop() {
        stack.pop();
        minTopStack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return minTopStack.peek();
    }
}
