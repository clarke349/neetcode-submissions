class Solution {
    public String removeDuplicates(String s, int k) {
        // editable copy of the string (we can delete from it in-place)
        StringBuilder result = new StringBuilder(s);

        // stack of run lengths, one entry per run, newest on top
        Deque<Integer> runLengths = new ArrayDeque<>();

        int i = 0; //index of the current character in the StringBuilder
        while (i < result.length()) {
            if (i == 0 || result.charAt(i) != result.charAt(i - 1)) {
                runLengths.push(1);
            } else {
                int newValue = runLengths.pop() + 1;
                runLengths.push(newValue);

                // check if we have a k duplicate
                if (runLengths.peek() == k) {
                    runLengths.pop();
                    result.delete(i - k + 1, i + 1);
                    i -= k;
                }
            }
            
            i++;
        }

        return result.toString();
    }
}