class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] target) {

        int[] myTri = new int[3];

        for (int[] tri : triplets) {

            if (tri[0] > target[0] ||
                tri[1] > target[1] ||
                tri[2] > target[2]) {
                continue;
            }

            myTri[0] = Integer.max(myTri[0], tri[0]);
            myTri[1] = Integer.max(myTri[1], tri[1]);
            myTri[2] = Integer.max(myTri[2], tri[2]);

            if (myTri[0] == target[0] &&
                myTri[1] == target[1] &&
                myTri[2] == target[2]) {
                return true;
            }
        }

        return false;
    }
}