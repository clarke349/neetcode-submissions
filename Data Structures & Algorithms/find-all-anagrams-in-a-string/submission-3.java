class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        if (p.length() > s.length()) return result;

        // Build frequency array for p
        int[] pFreq = new int[26]; // using int[] to acoid overflow for counts
        for (char c : p.toCharArray()) {
            pFreq[c - 'a']++;
        }

        // Build initial window
        int windowLength = p.length();
        int[] window = new int[26];
        for (int i = 0; i < windowLength; i++) {
            char c = s.charAt(i);
            window[c - 'a']++;
        }
        if (isAnagram(window, pFreq)) {
            result.add(0);
        }

        // Find anagrams
        for (int end = windowLength; end < s.length(); end++) {
            int start = end - windowLength + 1;

            int incomingIdx = s.charAt(end) - 'a';
            int outgoingIdx = s.charAt(start - 1) - 'a';

            window[incomingIdx]++;
            window[outgoingIdx]--;
            if (isAnagram(window, pFreq)) {
                result.add(start);
            }
        }

        return result;
    }

    private boolean isAnagram(int[] window, int[] expectedWindow) {
        return Arrays.equals(window, expectedWindow);
    }
}
