class Solution {
    public int evalRPN(String[] tokens) {
        if (tokens.length == 1) {
            return Integer.parseInt(tokens[0]);
        }
        // Use stack to store the numbers and when an operand appears , perform operation between
        // the last two integers;
        Stack<Integer> stack = new Stack<>();

        for (String s : tokens) {
            int result = 0;
            if (s.equals("+")) {
                stack.push( stack.pop() + stack.pop() );
            } else if (s.equals("-")) {
                int a = stack.pop();
                int b = stack.pop();
                stack.push(b - a);
            } else if (s.equals("*")) {
                stack.push( stack.pop() * stack.pop() );
            } else if (s.equals("/")) {
                int a = stack.pop();
                int b = stack.pop();
                stack.push( b / a );
            } else {
                stack.push( Integer.parseInt(s) );
            }
        }

        // Return the last element of stack as a final result when whole array is iterated
        return stack.peek();
    }
}
