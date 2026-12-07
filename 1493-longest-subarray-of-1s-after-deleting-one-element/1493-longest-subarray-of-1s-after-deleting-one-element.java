class Solution {
    public int longestSubarray(int[] nums) {
        
        int idx = -1, ans = 0, cntZero = 0, i = 0, j = 0, n = nums.length;

        while(j < n && i <= j){
            
            if(nums[j] == 0){
                i = idx + 1;
                idx = j;
            }
            ans = Integer.max(ans, (j - i + 1));
            j++;
        }
        return ans - 1;
    }
}