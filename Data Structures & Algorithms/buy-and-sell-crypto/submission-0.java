class Solution {
    public int maxProfit(int[] prices) {
        if (prices == null || prices.length == 0) return 0;

        int minPrice = prices[0]; // track minimum price
        int maxProfit = 0;        // track maximum profit

        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice; 
            maxProfit = Math.max(maxProfit, profit);

            // update minPrice
            minPrice = Math.min(minPrice, prices[i]); 
        }
        return maxProfit;
    }
}
