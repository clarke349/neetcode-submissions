class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        Queue<String> q = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();

        int result = 1;
        q.offer(beginWord);
        while (!q.isEmpty()) {
            int n = q.size();
            for (int i = 0; i < n; i++) {
                String current = q.poll();
                if (current.equals(endWord)) return result;

                for (String s : wordList) {
                    if (isValidTransition(current, s) && !seen.contains(s)) {
                        seen.add(s);
                        q.offer(s);
                    }
                }
            }
            result++;
        }

        return 0;
    }

    // returns true IFF there is a one letter differnece between s1 and s2
    private boolean isValidTransition(String s1, String s2) {
        if (s1.length() != s2.length()) return false;

        int diff = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) diff++;
            if (diff > 1) return false;
        }

        return diff == 1;
    }
}
