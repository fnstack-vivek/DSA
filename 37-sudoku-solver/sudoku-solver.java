class Solution {

    public boolean canNumBePlaced(char num, int ri, int ci, char[][] board) {

        // Check row
        for (int j = 0; j < 9; j++) {
            if (board[ri][j] == num) {
                return false;
            }
        }

        // Check column
        for (int i = 0; i < 9; i++) {
            if (board[i][ci] == num) {
                return false;
            }
        }

        // Check 3x3 subgrid// yaha use i/3*3 for SR and j/3*3 for SC(start column)
        int sr = (ri / 3) * 3;
        int sc = (ci / 3) * 3;

        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean helper(int rowIndex, int colIndex, char[][] board) {

        // Base case
        if (rowIndex == 9) {
            return true;
        }

        if (colIndex == 9) {
            return helper(rowIndex + 1, 0, board);
        }

        // If cell is already filled
        if (board[rowIndex][colIndex] != '.') {
            return helper(rowIndex, colIndex + 1, board);
        }

        // Try all 1-9 options
        for (char num = '1'; num <= '9'; num++) {

            if (canNumBePlaced(num, rowIndex, colIndex, board)) {

                board[rowIndex][colIndex] = num;

                boolean res = helper(rowIndex, colIndex + 1, board);

                if (res == true) {
                    return true;
                }

                // Backtracking
                board[rowIndex][colIndex] = '.';
            }
        }

        return false;
    }

    public void solveSudoku(char[][] board) {
        helper(0, 0, board);
    }
}