class Solution {
    public int maxProfit(int[] prices) {
        int m = 0;
        int l = 0;
        int r = 1;

        while (r < prices.length) {
            if (prices[l] < prices[r]) {
                int p = prices[r] - prices[l];
                m = Math.max(p, m);
            } else {
                l = r;
            }

            r++;
        }

        return m;
    }
}