class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int maxProfit  = Integer.MIN_VALUE;

        for(int i=0; i<prices.length; i++){
            buy = Math.min(buy, prices[i]);
            int profit = prices[i] - buy;
            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
        
    }
}