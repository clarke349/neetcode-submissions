class Solution {
    public int minimumTime(int n, int[][] relations, int[] time) {
        // STEP 1: Build the graph + count prerequisites
        List<List<Integer>> unlocks = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            unlocks.add(new ArrayList<>());
        }
        int[] prereqCount = new int[n + 1];
        for (int[] r : relations) {
            unlocks.get(r[0]).add(r[1]);
            prereqCount[r[1]]++;
        }

        // finishTime[c] = earliest month course c can be FINISHED
        int[] finishTime = new int[n + 1];

        // STEP 2: Courses with no prerequisites start right away.
        Queue<Integer> queue = new ArrayDeque<>();
        for (int c = 1; c <= n; c++) {
            if (prereqCount[c] == 0) {
                queue.offer(c);
                finishTime[c] = time[c - 1];
            }
        }

        // STEP 3: Take a course, then push its finish time onto the courses it unlocks.
        while (!queue.isEmpty()) {
            int course = queue.poll();
            for (int next : unlocks.get(course)) {
                // `next` can't start until its SLOWEST prerequisite finishes.
                finishTime[next] = Math.max(finishTime[next], finishTime[course] + time[next - 1]);
                if (--prereqCount[next] == 0) {      // all prerequisites done
                    queue.offer(next);
                }
            }
        }

        // STEP 4: Everything runs in parallel, so the last course to finish sets the total.
        int answer = 0;
        for (int c = 1; c <= n; c++) {
            answer = Math.max(answer, finishTime[c]);
        }
        return answer;
    }
}