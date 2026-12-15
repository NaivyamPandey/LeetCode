class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);

        int n = matrix.length;
        int s = 0;

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(s < k){
                    pq.offer(matrix[i][j]);
                    s++;
                }
                else{
                    pq.offer(matrix[i][j]);
                    pq.poll();
                    s++;
                }
            }
        }

        return pq.peek();
    }
}