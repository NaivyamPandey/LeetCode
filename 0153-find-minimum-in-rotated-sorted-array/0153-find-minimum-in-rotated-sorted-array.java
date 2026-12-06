class Solution {
    public int findMin(int[] nums) {
        if(nums.length == 1) return nums[0];
        int i = 0, j = nums.length - 1;
        while( i < j ){
            int mid = i + (j - i)/2;
            if(nums[i] < nums[j]){
                return nums[i];
            }
            else{
                if(nums[mid] > nums[j]){
                    i = mid + 1;
                }
                else{
                    j = mid;
                }
            }
        }
        return nums[i];
    }
}