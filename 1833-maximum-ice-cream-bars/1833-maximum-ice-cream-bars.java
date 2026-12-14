class Solution {
    public int maxIceCream(int[] costs, int coins) {

        int maxi = -1;

        for(int i = 0; i < costs.length; i++){
            maxi = Integer.max(maxi, costs[i]);
        }

        int[] freq = new int[maxi + 1];

        for(int i = 0; i < costs.length; i++){
            freq[costs[i]]++;
        }

        int ans = 0;

        for(int i = 1; i < freq.length; i++){
            while(freq[i] != 0){
                if(i <= coins){
                    ans++;
                    freq[i]--;
                    coins -= i;
                }
                else{
                    break;
                }
            }
        }

        return ans;
    }
}