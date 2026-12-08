class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        
        Map<Integer, Integer> mp = new HashMap<>();
        mp.put(0, 1);
        int preSum = 0, res = 0;
        for(int i = 0; i < nums.length; i++){
            preSum += nums[i];
            int mod = (preSum % k + k) % k;
            res += mp.getOrDefault(mod, 0);
            mp.put(mod, mp.getOrDefault(mod, 0) + 1);
        }
        return res;
    }
}