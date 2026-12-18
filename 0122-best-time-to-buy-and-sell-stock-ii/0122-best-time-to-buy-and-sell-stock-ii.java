class Solution {
    public int maxProfit(int[] prices) {
        int n=prices.length;
        int totalPrice=0;
        for(int i=1;i<n;i++){
            if(prices[i]>prices[i-1]){
                totalPrice+=prices[i]-prices[i-1];
            }
        }
        return totalPrice;
    }
}