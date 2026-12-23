class Solution {
    public int maxProfit(int k, int[] prices) {
        int[][][]dp=new int[prices.length+1][2][k+1];
        for(int[][]row:dp){
            for(int[]a:row){
                Arrays.fill(a,-1);
            }
        }
       
     return solve(prices,0,1,k,dp);   
    }
    public int solve(int[]arr,int idx,int buy,int cap,int[][][]dp){
        int n=arr.length;
        if(idx==n)return 0;
        if(cap==0)return 0;
        if(dp[idx][buy][cap]!=-1){
            return dp[idx][buy][cap];
        }
        int profit=0;
        if(buy==1){
            int take=-arr[idx]+solve(arr,idx+1,0,cap,dp);
            int notTake=0+solve(arr,idx+1,1,cap,dp);
            profit=Math.max(take,notTake);
        }else{
            int sell=arr[idx]+solve(arr,idx+1,1,cap-1,dp);
            int notsell=0+solve(arr,idx+1,0,cap,dp);
            profit=Math.max(sell,notsell);
        }
        return dp[idx][buy][cap]=profit;
    }
}