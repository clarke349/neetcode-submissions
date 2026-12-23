class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Set<Integer> visiting = new HashSet<>();
        Set<Integer> processed = new HashSet<>();
        List<Integer> output = new ArrayList<>();

        Map<Integer, List<Integer>> courses = new HashMap<>(); // course -> prerequisites list
        for (int i = 0; i < numCourses; i++) {
            courses.put(i, new ArrayList<>());
        }
        for (int[] p : prerequisites) {
            courses.get(p[0]).add(p[1]);
        }

        for (int c = 0; c < numCourses; c++) {
            if (!dfs(c, courses, visiting, processed, output)) return new int[0];;
        }

        int[] result = new int[output.size()];
        for (int i = 0; i < output.size(); i++) {
            result[i] = output.get(i);
        }
        return result;
    }

    private boolean dfs(int course, Map<Integer, List<Integer>> courses, Set<Integer> visiting, Set<Integer> processed, List<Integer> output) {
        if (visiting.contains(course)) return false;
        if (processed.contains(course)) return true;

        visiting.add(course);
        for (int c : courses.get(course)) {
            if (!dfs(c, courses, visiting, processed, output)) return false;
        }
        visiting.remove(course);
        processed.add(course);
        output.add(course);

        return true;
    }
}
