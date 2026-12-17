class Solution {
    public boolean isPalindrome(String s) {
       //going by method 1 of reversing the string
       StringBuilder st = new StringBuilder();
       for(char ch:s.toCharArray()){
        if(Character.isLetterOrDigit(ch)){
            st.append(Character.toLowerCase(ch));
        }
       }
       return st.toString().equals(st.reverse().toString());
    }
}
