class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        
        int minlen = Integer.MAX_VALUE;

        int i = 0, j = 0, sum = 0;

        while(j < nums.length){

            sum += nums[j];

            while(sum >= target && i <= j){
                minlen = Integer.min(minlen, (j - i + 1));
                sum -= nums[i];
                i++;
            }

            j++;
        }
        if(minlen == Integer.MAX_VALUE) return 0;
        return minlen;
    }
}