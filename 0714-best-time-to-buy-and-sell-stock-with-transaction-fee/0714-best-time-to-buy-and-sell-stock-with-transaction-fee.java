class Solution {
    public int maxProfit(int[] prices, int fee) {
        int[][]dp=new int[prices.length][2];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return solve(prices,0,1,fee,dp);
    }
    public int solve(int[]arr,int idx,int buy,int fee,int[][]dp){
        int n=arr.length;
        if(idx==n){
            return 0;
        }
        if(dp[idx][buy]!=-1){
            return dp[idx][buy];
        }
        int profit=0;
        if(buy==1){
            int take=-arr[idx]+solve(arr,idx+1,0,fee,dp);
            int notTake=0+solve(arr,idx+1,1,fee,dp);
             profit= Math.max(take,notTake);
        }else{
            int sell=arr[idx]+solve(arr,idx+1,1,fee,dp);
            int notsell=0+solve(arr,idx+1,0,fee,dp);

            profit=Math.max(sell-fee,notsell);
        }
        return dp[idx][buy]=profit;
    }
}