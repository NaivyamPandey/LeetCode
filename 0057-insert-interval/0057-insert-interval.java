class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> ansList = new ArrayList<>();
        int n = intervals.length;
        int i = 0;

        // Left Part
        while(i < n && intervals[i][1] < newInterval[0]){
            ansList.add(intervals[i]);
            i++;
        }

        // Insert interval
        while(i < n && intervals[i][0] <= newInterval[1]){
            newInterval[0] = Integer.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Integer.max(intervals[i][1], newInterval[1]);
            i++;
        }
        ansList.add(newInterval);

        // Right part
        while(i < n){
            ansList.add(intervals[i]);
            i++;
        }
        
        return ansList.toArray(new int[ansList.size()][]);
    }
}