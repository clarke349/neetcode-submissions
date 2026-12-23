class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Set<String> words = new HashSet<>(wordList);
        if (!words.contains(endWord))
            return 0;

        Queue<String> q = new ArrayDeque<>();
        q.offer(beginWord);
        int level = 1;

        while (!q.isEmpty()) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                String current = q.poll();
                if (current.equals(endWord))
                    return level;

                for (String next : neighbors(current)) {
                    if (words.remove(next)) { // valid and not yet visited
                        q.offer(next);
                    }
                }
            }
            level++;
        }
        return 0;
    }

    // Every word that differs from `word` by exactly one letter
    private List<String> neighbors(String word) {
        List<String> result = new ArrayList<>();
        for (int i = 0; i < word.length(); i++) {
            for (char c = 'a'; c <= 'z'; c++) {
                if (c == word.charAt(i))
                    continue;
                result.add(word.substring(0, i) + c + word.substring(i + 1));
            }
        }
        return result;
    }
}