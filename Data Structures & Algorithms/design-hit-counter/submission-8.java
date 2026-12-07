class HitCounter {
    private static final int WINDOW = 300;              // 5 minutes, in seconds
    private final Deque<Integer> hits = new ArrayDeque<>();

    public HitCounter() {}

    public void hit(int timestamp) {
        hits.addLast(timestamp);                        // timestamps arrive in increasing order
    }

    public int getHits(int timestamp) {
        // drop every hit older than the last 300 seconds
        while (!hits.isEmpty() && hits.peekFirst() <= timestamp - WINDOW) {
            hits.pollFirst();
        }
        return hits.size();
    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */
