class Solution {
    public boolean isValidSudoku(char[][] board) {
        int[] row = new int[9];
        int[] col = new int[9];
        int[][] smallBox = new int[3][3];

        for (int i=0; i<9; i++) {
            for (int j=0; j<9; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int mask = 1 << (board[i][j]-'0');
                if((row[i] & mask) != 0 ||
                    (col[j] & mask) != 0 ||
                    (smallBox[i/3][j/3] & mask) != 0) {
                        return false;
                    }
                
                row[i] = row[i] | mask;
                col[j] = col[j] | mask;
                smallBox[i/3][j/3] = smallBox[i/3][j/3] | mask;
            }
        }
        return true;
        
    }
}