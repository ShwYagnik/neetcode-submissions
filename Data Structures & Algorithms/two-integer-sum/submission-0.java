class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> numbersWithTheirIndices = new HashMap<>();
        int [] resultIndices = new int[2];//size =2 because they have asked for 2 elements that give the target hence
        int index1 =0; 
        int index2=0;
        for(int i=0;i<nums.length;i++) {
            if(numbersWithTheirIndices.containsKey(target-nums[i])) {
                index1 = i;
                index2= numbersWithTheirIndices.get(target-nums[i]);
                break;
            }
            numbersWithTheirIndices.put(nums[i],i);

        }
        if(index1<index2) {
            resultIndices[0]=index1;
            resultIndices[1]=index2;
        }
        else {
            resultIndices[0]=index2;
            resultIndices[1]=index1;
        }
        return resultIndices;

    }
}
