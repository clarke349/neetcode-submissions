class HitCounter {

    private final int N = 300;
    private final int[] times;
    private final int[] hits;

    public HitCounter() {
        times = new int[N];
        hits = new int[N];
    }
    
    public void hit(int timestamp) {
        int i = timestamp % N; // time this timestamp maps to

        // clear stale data
        if (times[i] != timestamp) {
            times[i] = timestamp;
            hits[i] = 0;
        }

        hits[i]++;
    }
    
    public int getHits(int timestamp) {
        int totalHits = 0;

        for (int i = 0; i < N; i++) {
            int age = timestamp - times[i];
            // check is necessary to avoid counting stale data
            if (age < N) {
                totalHits += hits[i];
            }
        }

        return totalHits;
    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */
