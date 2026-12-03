class Solution {
    public int maxProfit(int[] prices) {
        int minimumPrice = prices[0];
        int maximumProfit = 0;

        for(int i = 0; i < prices.length; i++){
            if(prices[i] < minimumPrice){
                minimumPrice = prices[i];
            }else{
                int profit = prices[i] - minimumPrice;
                maximumProfit = Math.max(maximumProfit, profit);
            }
        } 
        return maximumProfit;
    }
}