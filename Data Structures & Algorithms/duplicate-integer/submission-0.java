class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer,Boolean> recording = new HashMap<>();
        for(int n:nums) {
           if(recording.containsKey(n)) return true;
           recording.put(n,true);
        }
        return false;
    }
}