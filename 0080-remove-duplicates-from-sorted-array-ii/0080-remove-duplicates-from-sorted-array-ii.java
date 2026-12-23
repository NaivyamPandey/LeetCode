class Solution {
    public int removeDuplicates(int[] nums) {
        
        int num = Integer.MAX_VALUE;
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == num){
                if(count < 2){
                    count++;
                }
                else{
                    nums[i] = Integer.MAX_VALUE;
                }
            }
            else{
                num = nums[i];
                count = 1;
            }
        }

        int i = 0;

        while(i < nums.length && nums[i] != Integer.MAX_VALUE) i++;

        int j = i + 1;

        while(j < nums.length && nums[j] == Integer.MAX_VALUE) j++;

        while(j < nums.length && i < j){

            
            if(nums[i] == Integer.MAX_VALUE && nums[j] != Integer.MAX_VALUE){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            }
            else if(nums[i] == Integer.MAX_VALUE && nums[j] == Integer.MAX_VALUE){
                j++;
            }
            else if(nums[i] != Integer.MAX_VALUE && nums[j] != Integer.MAX_VALUE){
                i++;
            }
            else{
                i++;
                j++;
            }
        }

        int x = 0;

        while(x < nums.length){
            if(nums[x] == Integer.MAX_VALUE) break;
            x++;
        }

        return x;
    }
}