class Solution {
    public int minOperations(int[] nums, int x) {

        int n = nums.length;
        int i = 0, j = 0;
        int totalSum = 0, sum = 0, ans = -1;
        for(int itr = 0; itr < n; itr++){
            totalSum += nums[itr];
        }

        if(totalSum == x) return n;

        while(j < n && i <= j){

            sum += nums[j];
            int calX = totalSum - sum;

            while(i <= j && calX <= x){
                if(calX == x){
                    int len = j - i + 1;
                    if(ans == -1){
                        ans = n - len;
                    }
                    else{
                        ans = Math.min(ans, (n - len));
                    }
                }
                sum -= nums[i];
                calX = totalSum - sum;
                i++;
            }

            j++;
        }
        return ans;

    }
}