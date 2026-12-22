class Solution {
    public boolean isValid(String s) {
        if(s==null) return false;
        if(s.length()==0) return false;
        Map<Character,Character> openCloseMap = new HashMap<>();
        openCloseMap.put(')','(');
        openCloseMap.put('}','{');
        openCloseMap.put(']','[');
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()){
            if(openCloseMap.containsKey(c)){
                if(!(stack.isEmpty()) && stack.peek()==openCloseMap.get(c)){
                    stack.pop();
                }
                else {
                    return false;
                }
            }
            else {
                stack.push(c);
            }
        }
        if(stack.isEmpty()==false) return false;
        return true;
    }
}
