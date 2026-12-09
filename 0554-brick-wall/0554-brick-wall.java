class Solution {
    public int leastBricks(List<List<Integer>> wall) {
        
        Map<Long, Integer> map = new HashMap<>();
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(b[1], a[1]));
        long preSum = 0;
        for(List<Integer> list : wall){
            preSum = 0;
            for(int e : list){
                preSum += e;
                map.put(preSum, map.getOrDefault(preSum, 0) + 1);
            }
        }
        for(Map.Entry<Long, Integer> entry : map.entrySet()){
            pq.offer(new long[]{entry.getKey(), entry.getValue()});
        }
        pq.poll();
        if(pq.isEmpty()) return wall.size();
        return wall.size() - (int)pq.poll()[1];
    }
}