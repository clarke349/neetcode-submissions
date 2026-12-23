class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // O(1) lookup for valid words
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord)) return 0;

        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        words.remove(beginWord);          // acts as "seen": remove words once queued
        int level = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                char[] chars = q.poll().toCharArray();
                // Try changing each position to every other letter
                for (int pos = 0; pos < chars.length; pos++) {
                    char original = chars[pos];
                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[pos] = c;
                        String next = new String(chars);
                        if (next.equals(endWord)) return level + 1;
                        if (words.remove(next)) {   // true only if unvisited and valid
                            q.offer(next);
                        }
                    }
                    chars[pos] = original;          // restore before the next position
                }
            }
            level++;
        }
        return 0;
    }
}