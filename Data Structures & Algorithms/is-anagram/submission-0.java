class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        int nums[] = new int[26];
        int sum=0;
        for(int i=0;i<s.length();i++) {
            nums[s.charAt(i)-'a']++;
        }
        for(int i=0;i<t.length();i++) {
            nums[t.charAt(i)-'a']--;
        }
        for(int i=0;i<26;i++) {
            if(nums[i]!=0) return false;
        }
        return true;
    }
}
