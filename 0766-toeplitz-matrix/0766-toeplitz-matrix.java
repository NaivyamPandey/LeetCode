class Solution {
    public boolean isToeplitzMatrix(int[][] matrix) {
        int j = matrix[0].length - 1;
        while(j >= 0){
            int x = 0, y = j;
            while(x < matrix.length && y < matrix[0].length){
                if(matrix[0][j] != matrix[x++][y++]) return false;
            }
            j--;
        }

        int i = 0;
        while(i < matrix.length){
            int x = i, y = 0;
            while(x < matrix.length && y < matrix[0].length){
                if(matrix[i][0] != matrix[x++][y++]) return false;
            }
            i++;
        }
        return true;
    }
}