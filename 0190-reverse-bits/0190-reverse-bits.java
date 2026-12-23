class Solution {

    public int reverseBits(int n) {
        
        StringBuilder sb = new StringBuilder();

        while(n > 0 || sb.length() < 32){
            sb.append(n % 2);
            n /= 2;
        }

        int ans = 0;

        for(int i = sb.length() - 1; i >= 0; i--){
            
            ans += Math.pow(2, (sb.length() - i - 1)) * (sb.charAt(i) - '0');

        }

        return ans;
    }
}
