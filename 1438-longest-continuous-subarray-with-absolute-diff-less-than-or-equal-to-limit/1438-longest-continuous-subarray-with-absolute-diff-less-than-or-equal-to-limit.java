class Solution {
    public int longestSubarray(int[] nums, int limit) {

        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        Queue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        int i = 0, j = 0, ans = 0;

        while(j < nums.length){

            minHeap.offer(new int[]{nums[j], j});
            maxHeap.offer(new int[]{nums[j], j});

            while((maxHeap.peek()[0] - minHeap.peek()[0]) > limit){

                i = Integer.min(maxHeap.peek()[1], minHeap.peek()[1]) + 1;

                while(minHeap.peek()[1] < i) minHeap.poll();

                while(maxHeap.peek()[1] < i) maxHeap.poll();

            }

            ans = Integer.max(ans, (j - i + 1));
            j++;
        }
        return ans;
    }
}