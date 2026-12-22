class Solution {
    public int threeSumClosest(int[] nums, int target) {

        Arrays.sort(nums);
        
        int diff = Integer.MAX_VALUE;
        int ans = Integer.MAX_VALUE;

        for(int i = 0; i < nums.length - 2; i++){
            int j = i + 1;
            int k = nums.length - 1;
            while(j < k){
                int sum = nums[i] + nums[j] + nums[k];
                if(sum == target) return sum;
                else if(sum < target) j++;
                else k--;
                int temp = Math.abs(sum - target);
                if(temp < diff){
                    ans = sum;
                    diff =  temp;
                }
            }
        }
        return ans;
    }
}