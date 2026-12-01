class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (char ch : tasks) {
            freq[ch - 'A']++;
        }

        // Step 2: Find maximum frequency
        int maxFreq = 0;

        for (int i = 0; i < 26; i++) {
            maxFreq = Math.max(maxFreq, freq[i]);
        }

        // Step 3: Count tasks having maximum frequency
        int count = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] == maxFreq) {
                count++;
            }
        }

        // Step 4: Calculate minimum intervals
        int result = (maxFreq - 1) * (n + 1) + count;

        return Math.max(tasks.length, result);
    }
}