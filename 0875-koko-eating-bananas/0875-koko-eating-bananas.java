class Solution {

    public static int calHour(int[] piles, int h){
        int totHour = 0;
        for(int i = 0; i < piles.length; i++){
            totHour += Math.ceil((double)piles[i] / h);
        }
        return totHour;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int maxPile = 0, minPile = 1;
        for(int i = 0; i < piles.length; i++){
            maxPile = Integer.max(maxPile, piles[i]);
        }
        while(minPile <= maxPile){
            int midPile = minPile + (maxPile - minPile) / 2;
            int ans = calHour(piles, midPile);
            System.out.println(midPile + " " + ans);
            if(ans <= h){
                maxPile = midPile - 1;
            }
            else if(ans > h){
                minPile = midPile + 1;
            }
        }
        return minPile;
    }
}