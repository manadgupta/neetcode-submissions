class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        
        int minRow = 0;
        int minCol = 0;
        int maxRow = matrix.length;
        int maxCol = matrix[0].length;

        List<Integer> ans = new ArrayList<Integer>();

        int totalElements = maxRow*maxCol;
        int ctr = 0;
        while (ctr < totalElements){

            for (int i=minCol; i<maxCol; i++) {
                ans.add(matrix[minRow][i]);
                ctr++;
            }
            minRow++;

            for(int j=minRow ; j<maxRow; j++) {
                ans.add(matrix[j][maxCol-1]);
                ctr++;
            }
            maxCol--;

            if (minRow < maxRow) {
                for(int i=maxCol-1; i>=minCol; i--) {
                ans.add(matrix[maxRow-1][i]);
                ctr++;
            }
            }
            maxRow--;

            if (minCol < maxCol) {
                for(int i=maxRow-1; i>=minRow; i--) {
                ans.add(matrix[i][minCol]);
                ctr++;
            }
            }
            minCol++;
        }
        return ans;
    }
}