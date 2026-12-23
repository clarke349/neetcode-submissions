class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        // O(1) lookup for valid words
        Set<String> unseen = new HashSet<>(wordList);
        if (!unseen.contains(endWord))
            return 0;

        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        unseen.remove(beginWord); // acts as "seen": remove words once queued
        int level = 1;

        while (!q.isEmpty()) {
            int levelSize = q.size();
            for (int i = 0; i < levelSize; i++) {
                String current = q.poll();
                if (current.equals(endWord)) return level;
                enqueueNeighbors(current, unseen, q);
            }
            level++;
        }
        return 0;
    }

    // Adds every unvisited dictionary word that is one letter away from `word`
    private void enqueueNeighbors(String word, Set<String> unvisited, Queue<String> queue) {
        char[] letters = word.toCharArray();

        for (int position = 0; position < letters.length; position++) {
            char originalLetter = letters[position];

            for (char replacement = 'a'; replacement <= 'z'; replacement++) {
                letters[position] = replacement;
                String candidate = new String(letters);
                if (unvisited.remove(candidate)) {   // real word, first time seen
                    queue.offer(candidate);
                }
            }
            letters[position] = originalLetter;      // restore before the next position
        }
    }
}