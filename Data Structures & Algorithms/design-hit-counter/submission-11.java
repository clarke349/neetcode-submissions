class HitCounter {

    private static final int N = 300;
    private final int[] times;
    private final int[] hits;

    public HitCounter() {
        times = new int[N];
        hits = new int[N];
    }
    
    public void hit(int timestamp) {
        int bucket = timestamp % N;
        
        // update current bucket if data is stale
        if (times[bucket] != timestamp) {
            times[bucket] = timestamp;
            hits[bucket] = 0;
        }
    
        hits[bucket]++;
    }
    
    public int getHits(int timestamp) {
        int totalHits = 0;

        for (int i = 0; i < N; i++) {
            if (times[i] <= timestamp - N) continue; // skip stale data outside of window
            totalHits += hits[i];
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
