class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int ans = Integer.MIN_VALUE;
        int min = prices[0];
        for(int i = 0; i<n; i++){
            ans = Math.max(ans , prices[i] - min);
            min = Math.min(min , prices[i]);
        }
        return ans;
    }
}