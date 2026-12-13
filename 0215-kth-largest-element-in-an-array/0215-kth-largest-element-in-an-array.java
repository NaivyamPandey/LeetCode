class Solution {
    public int findKthLargest(int[] nums, int k) {
        
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        int i = 0;

        while(i < k){
            pq.offer(nums[i]);
            i++;
        }

        while(i < nums.length){
            pq.offer(nums[i]);
            pq.poll();
            i++;
        }
        return pq.peek();
    }
}