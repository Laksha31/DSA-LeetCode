class Solution {
    public int leastInterval(char[] tasks, int n) {

        int[] count = new int[26];

        for (int i = 0; i < tasks.length; i++) {
            count[tasks[i] - 'A']++;
        }

        int max = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] > max) {
                max = count[i];
            }
        }

        int maxCount = 0;

        for (int i = 0; i < 26; i++) {
            if (count[i] == max) {
                maxCount++;
            }
        }

        int answer = (max - 1) * (n + 1) + maxCount;

        return Math.max(answer, tasks.length);
    }
}
