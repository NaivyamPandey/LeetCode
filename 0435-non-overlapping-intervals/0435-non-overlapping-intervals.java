class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        
        Arrays.sort(intervals, (a, b) -> {
            int diff = a[0] - b[0];
            if(diff != 0) return diff;
            return a[1] - b[1];
        });

        int count = 0, i = 0, j = 1;
        while(j < intervals.length){
            int s1 = intervals[i][0];
            int e1 = intervals[i][1];
            int s2 = intervals[j][0];
            int e2 = intervals[j][1];
            if(s2 < e1){
                if(e2 < e1){
                    i = j;
                }
                count++;
            }
            else{
                i = j;
            }
            j++;
        }
        return count;
    }
}