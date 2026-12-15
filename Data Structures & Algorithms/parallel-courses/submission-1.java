class Solution {
    public int minimumSemesters(int n, int[][] relations) {
        // course -> its prerequisites
        Map<Integer, List<Integer>> prereqs = new HashMap<>();
        for (int[] r : relations) {
            prereqs.computeIfAbsent(r[1], k -> new ArrayList<>()).add(r[0]);
        }

        Set<Integer> visiting = new HashSet<>();
        Map<Integer, Integer> memo = new HashMap<>(); // course -> longest chain ending at it

        int semesters = 0;
        for (int c = 1; c <= n; c++) { // every course, not just map keys
            int len = chainLength(c, prereqs, visiting, memo);
            if (len == -1)
                return -1; // cycle
            semesters = Math.max(semesters, len);
        }
        return semesters;
    }

    // Returns the length of the longest prerequisite chain ending at `course`, or -1 if there's a
    // cycle.
    private int chainLength(int course, Map<Integer, List<Integer>> prereqs, Set<Integer> visiting,
        Map<Integer, Integer> memo) {
        if (visiting.contains(course))
            return -1; // back on the current path = cycle
        if (memo.containsKey(course))
            return memo.get(course);

        visiting.add(course);
        int longest = 1; // the course itself takes 1 semester
        for (int p : prereqs.getOrDefault(course, List.of())) { // fixes the NPE
            int len = chainLength(p, prereqs, visiting, memo);
            if (len == -1)
                return -1;
            longest = Math.max(longest, len + 1);
        }
        visiting.remove(course);

        memo.put(course, longest);
        return longest;
    }
}