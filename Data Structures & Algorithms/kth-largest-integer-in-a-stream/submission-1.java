class KthLargest {

    private PriorityQueue<Integer> priorityQueue = null;
    private int k;
    public KthLargest(int k, int[] nums) {
        this.k=k;
        this.priorityQueue = new PriorityQueue<>((a,b)->a-b);
        for(int n : nums){
            this.priorityQueue.add(n);
        }
    }
    
    public int add(int val) {
        this.priorityQueue.add(val);
        if(this.priorityQueue.size()>k){
            while(this.priorityQueue.size()>k){
                this.priorityQueue.poll();
            }
        }
        return this.priorityQueue.peek();
    }
}
