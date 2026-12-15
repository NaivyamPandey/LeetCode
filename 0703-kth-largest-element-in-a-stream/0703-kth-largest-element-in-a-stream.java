class KthLargest {

    PriorityQueue<Integer> pq = new PriorityQueue<>();
    int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;

        int i = 0;
        while(i < k && i < nums.length){
            pq.offer(nums[i]);
            i++;
        }
        while(i < nums.length){
            pq.offer(nums[i]);
            pq.poll();
            i++;
        }
    }
    
    public int add(int val) {
       pq.offer(val);
       if(pq.size() > k) pq.poll();
       return pq.peek();
    }
}

/**
 * Your KthLargest object will be instantiated and called as such:
 * KthLargest obj = new KthLargest(k, nums);
 * int param_1 = obj.add(val);
 */