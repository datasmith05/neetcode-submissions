class Solution {
    public int evalRPN(String[] tokens) {
        //Use stack to store the numbers and when an operand appears , perform operation between the last two integers;
        Stack<Integer> stack = new Stack<>();

        for( String s : tokens ) {
            if( s.equals("+") ) {
                int a = stack.pop();
                int b = stack.pop();
                int result = a + b;
                stack.push(result);
            } else if( s.equals("-") ) {
                int a = stack.pop();
                int b = stack.pop();
                int result = b - a;
                stack.push(result);
            } else if( s.equals("*") ) {
                int a = stack.pop();
                int b = stack.pop();
                int result = a * b;
                stack.push(result);
            } else if( s.equals("/") ) {
                int a = stack.pop();
                int b = stack.pop();
                int result = b / a;
                stack.push(result);
            } else {
                int num = Integer.parseInt(s);
                stack.push(num);
            }
        }

        //Return the last element of stack as a final result when whole array is iterated
        return stack.peek();

    }
}
