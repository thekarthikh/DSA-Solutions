class Solution{
    public static int maxProfit(int[] prices){
        int minPrice = prices[0];
        int maxProfit = 0;

        for(int price : prices){
            if(minPrice > price){
                minPrice = price;
            }

            int profit = price - minPrice;

            if(profit > maxProfit){
                maxProfit = profit;
            }
        }
        return maxProfit;


    }
}