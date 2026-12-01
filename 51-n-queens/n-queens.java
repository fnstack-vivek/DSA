
class Solution {

    List<List<String>> ans = new ArrayList<>();

    public boolean check(int rowIdx, int colIdx, int n, int[][] board) {

        int row = rowIdx;
        int col = colIdx;
      //check for left side in col.
        while (col >= 0) {
            if (board[row][col] == 1) return false;
            col--;
        }

        row = rowIdx;
        col = colIdx;
        // uppper left diagonal check
        while (row >= 0 && col >= 0) {
            if (board[row][col] == 1) return false;
            row--;
            col--;
        }

        row = rowIdx;
        col = colIdx;
      // lower  left diagonal check
        while (row < n && col >= 0) {
            if (board[row][col] == 1) return false;
            row++;
            col--;
        }

        return true;
    }

    public void helper(int colIdx, int[][] board, int n) {

        if (colIdx == n) {

            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {

                StringBuilder sb = new StringBuilder();

                for (int j = 0; j < n; j++) {
                    if (board[i][j] == 1) {
                        sb.append('Q');
                    } else {
                        sb.append('.');
                    }
                }

                temp.add(sb.toString());
            }

            ans.add(temp);
            return;
        }

        for (int rowIdx = 0; rowIdx < n; rowIdx++) {

            if (check(rowIdx, colIdx, n, board)) {

                board[rowIdx][colIdx] = 1;

                helper(colIdx + 1, board, n);

                board[rowIdx][colIdx] = 0;
            }
        }
    }

    public List<List<String>> solveNQueens(int n) {

        ans.clear();

        int[][] board = new int[n][n];

        helper(0, board, n);

        return ans;
    }
}
