class Solution {
    public int lastStoneWeight(int[] stones) {
        int lastStoneWeight =0;
        if(stones.length==0) return lastStoneWeight;
        //build a max heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int stone : stones){
            maxHeap.offer(stone);
        }
        //create a loop where we pop the root elements of the heap until only one element remains in the heap
        while(maxHeap.size()!=0){
            if(maxHeap.size()==1) return maxHeap.poll();
            int first = maxHeap.poll();
            int second = maxHeap.poll();
            if(first==second) continue;
            if(first-second>0)maxHeap.offer(first-second);
            else maxHeap.offer(second-first);
        }
        return lastStoneWeight;
    }
}
