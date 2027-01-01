class MinStack {

    //Create two stack one for storing the numbers and another for storing the minimum number so far 
    private Stack<Integer> stack;
    private Stack<Integer> minStack;

    //Constructor for initializing both the stack
    public MinStack() {
       stack = new Stack<>();
       minStack = new Stack<>();
    }
    
    //Push into stack
    //If the value is minimum than the minimum number the push it into minimum stack
    public void push(int val) {
        stack.push(val);
        if( minStack.isEmpty() ) { 
            minStack.push(val); 
        } else if( val <= minStack.peek() ) {
            minStack.push(val);
        }
    }
    
    //Pop the element 
    //If the pop element is equal to top element of minimum stack then pop it from minimum stack as well
    public void pop() {
        if( stack.isEmpty() ) {
            return;
        } 
        
        if( stack.peek().equals(minStack.peek()) ) {
            minStack.pop();
        }
        stack.pop();
    }
    
    //Return the top element from stack
    public int top() {
        return stack.peek();
    }
    
    //Return the top element from the minimum stack
    public int getMin() {
        return minStack.peek();
    }
}
