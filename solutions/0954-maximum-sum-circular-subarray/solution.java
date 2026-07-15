class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int totalSum = nums[0];

        int maxSum = nums[0];
        int currentMax = nums[0];

        int minSum = nums[0];
        int currentMin = nums[0];

        for (int i = 1; i < nums.length; i++) {

            totalSum = totalSum + nums[i];

            if (currentMax < 0) {
                currentMax = nums[i];
            } else {
                currentMax = currentMax + nums[i];
            }

            if (currentMax > maxSum) {
                maxSum = currentMax;
            }

            if (currentMin > 0) {
                currentMin = nums[i];
            } else {
                currentMin = currentMin + nums[i];
            }

            if (currentMin < minSum) {
                minSum = currentMin;
            }
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }
}
