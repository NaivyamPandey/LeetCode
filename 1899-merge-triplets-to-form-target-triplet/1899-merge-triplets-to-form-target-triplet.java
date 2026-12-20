
// More optimization to reduce unnecessary operations

class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {
        
        int[] myTri = new int[] {0, 0, 0};

        for(int i = 0; i < triplets.length; i++){
            if(!(
                triplets[i][0] > target[0] || 
                triplets[i][1] > target[1] || 
                triplets[i][2] > target[2]
            )){
                myTri[0] = Integer.max(myTri[0], triplets[i][0]);
                myTri[1] = Integer.max(myTri[1], triplets[i][1]);
                myTri[2] = Integer.max(myTri[2], triplets[i][2]);
            }
            else{
                continue;
            }

            if(
                myTri[0] == target[0] &&
                myTri[1] == target[1] &&
                myTri[2] == target[2]
            ) return true;
        }

        return false;
    }
}