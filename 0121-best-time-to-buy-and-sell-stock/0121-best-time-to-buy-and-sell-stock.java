class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
       int min_price=prices[0];
       int max_prof=0;
       for(int i=1;i<n;i++){
        min_price=Math.min(min_price,prices[i]);
        max_prof=Math.max(max_prof,prices[i]-min_price);
       }
       return max_prof;
    }
}