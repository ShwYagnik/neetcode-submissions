class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int result[]=new int[2];
        Map<Integer, Integer> elementWithTheirIndices = new HashMap<>();
        for(int i=0;i<numbers.length;i++){
            if(elementWithTheirIndices.containsKey(target-numbers[i])){
                result[0]= elementWithTheirIndices.get(target-numbers[i])+1;
                result[1]=i+1;
                break;
            }
            else elementWithTheirIndices.put(numbers[i],i);
        }
        return result;
    }
}
