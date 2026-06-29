class Solution {
    public int maxProfit(int[] prices) {

        int max = 0, max1 = 0;
        int buy = prices[0], sell;
        int len = prices.length;

        for (int i = 1; i < len; i++) {

            sell = prices[i];
            max1 = sell - buy;

            if (max1 > max) {
                max = max1;
            }

            if (prices[i] < buy) {
                buy = prices[i];
            }
        }

        return max;
    }
}
