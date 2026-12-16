class HitCounter {

    private final int N = 300;
    private int[] times;
    private int[] hits;

    public HitCounter() {
        times = new int[N];
        hits = new int[N];
    }
    
    public void hit(int timestamp) {
        int bucket = timestamp % N;

        // reset hits / clear stale hit data
        if (times[bucket] != timestamp) {
            times[bucket] = timestamp;
            hits[bucket] = 0;
        }
        hits[bucket]++;
    }
    
    public int getHits(int timestamp) {
        int total = 0;
        for (int i = 0; i < N; i++) {
            int age = timestamp - times[i];
            if (age < 300) {
                total += hits[i];
            }
        }
        return total;
    }
}

/**
 * Your HitCounter object will be instantiated and called as such:
 * HitCounter obj = new HitCounter();
 * obj.hit(timestamp);
 * int param_2 = obj.getHits(timestamp);
 */
