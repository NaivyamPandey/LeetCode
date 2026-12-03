class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> {
            int diff = Integer.compare(a[0], b[0]);
            if(diff != 0) return diff;
            return Integer.compare(a[1], b[1]);
        });
        int arrows = 0;

        for(int i = 0; i < points.length; i++){
            System.out.println(points[i][0] + "  ---  " + points[i][1]);
        }

        int start = points[0][0];
        int end = points[0][1];
        int i = 1;

        while( i < points.length ){
            int nextStart = points[i][0];
            int nextEnd = points[i][1];
            if(nextStart <= end){
                start = Integer.min(start, nextStart);
                end = Integer.min(end, nextEnd);
                i++;
            }
            else{
                arrows++;
                start = nextStart;
                end = nextEnd;
                i++;
            }

        }
        return arrows + 1;
    }
}