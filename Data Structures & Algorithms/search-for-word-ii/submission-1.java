class Solution {
    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word; // non-null if a word ends here
    }

    private TrieNode buildTrie(String[] words) {
        TrieNode root = new TrieNode();
        for (String w : words) {
            TrieNode node = root;
            for (char ch : w.toCharArray()) {
                int idx = ch - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new TrieNode(); // create the path if missing
                }
                node = node.children[idx]; // step down one letter
            }
            node.word = w; // mark the end of this word
        }
        return root;
    }

    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root = buildTrie(words);
        List<String> result = new ArrayList<>();

        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                dfs(board, r, c, root, result);
            }
        }
        return result;
    }

    private void dfs(char[][] board, int r, int c, TrieNode parent, List<String> result) {
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length)
            return;

        char ch = board[r][c];
        if (ch == '#')
            return; // already visited
        TrieNode node = parent.children[ch - 'a'];
        if (node == null)
            return; // no word continues this way: stop

        if (node.word != null) { // found a word
            result.add(node.word);
            node.word = null; // so it's never added twice
        }

        board[r][c] = '#'; // mark visiting
        for (int[] d : DIRS) {
            dfs(board, r + d[0], c + d[1], node, result); // try every neighbor
        }
        board[r][c] = ch; // unmark visiting
    }

    // buildTrie(...) and the TrieNode class from above go here
}