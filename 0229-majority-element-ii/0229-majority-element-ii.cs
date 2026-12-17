public class Solution {
    public IList<int> MajorityElement(int[] nums) {
        List<int> list = new();

        int? ele1 = null;
        int? ele2 = null;
        
        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i < nums.Length; i++){

            if(ele1 == null || nums[i] == ele1){
                ele1 = nums[i];
                count1++;
            }
            else if(ele2 == null || nums[i] == ele2){
                ele2 = nums[i];
                count2++;
            }
            else{
                if(count1 == 0){
                    ele1 = nums[i];
                    count1++;
                }
                else if(count2 == 0){
                    ele2 = nums[i];
                    count2++;
                }
                else{
                    count1--;
                    count2--;
                }
            }
        }

        int freq1 = 0, freq2 = 0;

        for(int i = 0; i < nums.Length; i++){
            if(nums[i] == ele1) freq1++;
            else if(nums[i] == ele2) freq2++;
        }
        
        if(ele1 != null && (double)freq1 > (double)nums.Length/3) list.Add(ele1.Value);
        if(ele2 != null && (double)freq2 > (double)nums.Length/3) list.Add(ele2.Value);

        return list;
    }
}