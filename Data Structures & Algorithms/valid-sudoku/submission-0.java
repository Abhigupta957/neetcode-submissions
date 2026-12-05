class Solution {
    public boolean isValidSudoku(char[][] board) {

        // all rows and columns
        for (int i = 0; i < 9; i++) {

            HashSet<Character> row = new HashSet<>();
            HashSet<Character> col = new HashSet<>();

            for (int j = 0; j < 9; j++) {

                // row
                if (board[i][j] != '.') {
                    if (row.contains(board[i][j])) {
                        return false;
                    }
                    row.add(board[i][j]);
                }

                //column
                if (board[j][i] != '.') {
                    if (col.contains(board[j][i])) {
                        return false;
                    }
                    col.add(board[j][i]);
                }
            }
        }

        // all 3x3 boxes
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                HashSet<Character> box = new HashSet<>();

                for (int i = row; i < row + 3; i++) {
                    for (int j = col; j < col + 3; j++) {

                        char num = board[i][j];

                        if (num != '.') {
                            if (box.contains(num)) {
                                return false;
                            }
                            box.add(num);
                        }
                    }
                }
            }
        }
        return true;
    }
}
