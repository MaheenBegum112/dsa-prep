class Solution {
    public int maxProfit(int[] prices) {
        int cp = prices[0];
        int maxprofit = 0;

        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < cp) {
                cp = prices[i];
            } else {
                int profit = prices[i] - cp;
                if (profit > maxprofit) {
                    maxprofit = profit;
                }
            }
        }

        return maxprofit;
    }
}