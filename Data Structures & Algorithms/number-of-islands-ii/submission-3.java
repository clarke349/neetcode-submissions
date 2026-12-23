/*
The idea in one sentence

Every land cell points to the leader of its island. Two cells are on the same island if they have
the same leader, and count tracks how many islands there are right now.

What happens when you add land
New land = a new island. count++. The cell is its own leader.
Check its 4 neighbors. For each neighbor that's land:
If they have different leaders, they're separate islands that this cell just connected. Merge them
and count--. If they have the same leader, they're already the same island. Do nothing. Record
count.

That's the whole algorithm.
*/
class Solution {
    private int[] parent;

    public List<Integer> numIslands2(int m, int n, int[][] positions) {
        parent = new int[m * n];
        Arrays.fill(parent, -1); // -1 = water
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        List<Integer> result = new ArrayList<>();
        int islands = 0;

        for (int[] pos : positions) {
            int cell = pos[0] * n + pos[1];
            if (parent[cell] != -1) { // already land (duplicate position)
                result.add(islands);
                continue;
            }
            parent[cell] = cell; // new land is its own leader
            islands++;

            for (int[] d : directions) {
                int row = pos[0] + d[0], col = pos[1] + d[1];
                int neighbor = row * n + col;
                if (row < 0 || row >= m || col < 0 || col >= n || parent[neighbor] == -1)
                    continue;

                int a = find(cell), b = find(neighbor);
                if (a != b) { // two separate islands just connected
                    parent[b] = a;
                    islands--;
                }
            }
            result.add(islands);
        }
        return result;
    }

    // Follow pointers to the island's leader, flattening the path on the way back
    private int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);
        return parent[x];
    }
}