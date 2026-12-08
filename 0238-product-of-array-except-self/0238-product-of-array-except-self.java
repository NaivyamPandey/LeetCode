class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        int[] suffProd = new int[n];
        suffProd[n-1] = nums[n-1];

        for(int i = n-2; i >= 0; i--){
            suffProd[i] = suffProd[i+1] * nums[i];
        }

        ans[0] = suffProd[1];
        ans[n-1] = suffProd[n-1];
        int preProd = nums[0];
        for(int i = 1; i < n - 1; i++){
            ans[i] = preProd * suffProd[i+1];
            preProd = preProd * nums[i];
        }
        ans[n-1] = preProd;
        return ans;
    }
}