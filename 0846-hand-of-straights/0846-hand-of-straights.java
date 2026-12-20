class Solution {

    public boolean isNStraightHand(int[] hand, int groupSize) {
        int n = hand.length;
        
        // to assure that ans is possible
        if(n % groupSize != 0) return false;

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < n; i++){
            int value = map.getOrDefault(hand[i], 0);
            map.put(hand[i], value + 1);
            if(value == 0){
                pq.offer(hand[i]);
            }
        }

        while(!pq.isEmpty()){
            int i = 0;
            int startEle = pq.peek();
            while(i < groupSize){
                int value = map.getOrDefault(startEle, 0);
                if(value == 0) return false;
                if(value == 1){
                    if(startEle != pq.peek()) return false;
                    pq.poll();
                }
                map.put(startEle, value - 1);
                startEle = startEle + 1;
                i++;
            }
        }
        return true;
    }
}