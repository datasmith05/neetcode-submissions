class Solution {
    public boolean isValid(String s) {
        //Using the stack 
        Stack<Character> stack = new Stack<>();

        //HashMap for storing closing parenthesis as key and opening parenthesis as a value
        Map<Character, Character> closeToOpen = new HashMap<>();
        closeToOpen.put(')', '(');
        closeToOpen.put(']', '[');
        closeToOpen.put('}', '{');

        //For every character is string if it is opening parenthesis then push it to the stack and if it closing parenthesis then check if the top of the stack is the corresponding opening parenthesis and then pop from the stack
        for (char c : s.toCharArray()) {
            if(closeToOpen.containsKey(c)) {
                if(!stack.isEmpty() && stack.peek() == closeToOpen.get(c)){
                    stack.pop();
                } else {
                    return false;
                }
            } else {
                stack.push(c);
            }
        }
        
        //If the stack is empty then the parenthesis are valid and are in correct order
        return stack.isEmpty();
    }
}
