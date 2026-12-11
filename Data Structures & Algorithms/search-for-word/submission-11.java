class Solution {
    private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    public boolean exist(char[][] board, String word) {
        final int ROWS = board.length;
        final int COLS = board[0].length;

        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                if (dfs(board, word, 0, r, c)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int i, int r, int c) {
        final int ROWS = board.length;
        final int COLS = board[0].length;

        if (i == word.length()) return true; // matched every letter
        if (r < 0 || r >= ROWS) return false;
        if (c < 0 || c >= COLS) return false;

        char visiting = board[r][c];
        if (board[r][c] != word.charAt(i)) return false;
        board[r][c] = '#'; // mark cell as visited
        boolean found = false;
        for (int[] d : DIRS) {
            if (dfs(board, word, i + 1, r + d[0], c + d[1])) {
                found = true;
                break;
            }
        }
        board[r][c] = visiting;

        return found;
    }
}
