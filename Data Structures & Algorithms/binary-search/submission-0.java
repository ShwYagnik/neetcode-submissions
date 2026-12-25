class Solution {
    public int search(int[] nums, int target) {
        if(nums.length==0) return -1;
        int index = find(0,nums.length-1,target,nums);
        return index;
    }
    public int find (int low, int high, int target, int[] array){
        if(low>high) return -1;
        int mid = low+(high-low)/2;
        if(array[mid]==target) return mid;
        if(array[mid]<target) return find(mid+1,high,target,array);
        else return find(low,mid-1,target,array);
    }
}
