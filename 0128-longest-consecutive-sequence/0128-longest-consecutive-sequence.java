class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);
        }

        int count = 0;
        int ans = 0;
        
        for(int e : set){
            int temp = e;
            if(!set.contains(e - 1)){
                while(set.contains(temp)){
                    count++;
                    temp++;
                }
            }
            ans = Integer.max(ans, count);
            count = 0;
        }
        
        return ans;
    }
}