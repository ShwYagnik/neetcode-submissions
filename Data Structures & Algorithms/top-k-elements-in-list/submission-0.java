class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        //using min heap
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int num : nums){
            if(freqMap.containsKey(num)){
                freqMap.put(num,freqMap.get(num)+1);
            }
            else freqMap.put(num,1);
        }
        //creating a min heap using a priority queue
        PriorityQueue<int[]> minHeap= new PriorityQueue<>((a,b)->a[0]-b[0]);
        for(Map.Entry<Integer,Integer> entry : freqMap.entrySet()){
            minHeap.offer(new int[]{entry.getValue(),entry.getKey()});
            if(minHeap.size()>k){
                minHeap.poll();
            }
        }
        int[] result = new int[k];
        for(int i=0;i<k;i++){
            result[i]=minHeap.poll()[1];
        }
        return result;
        
    }
}
