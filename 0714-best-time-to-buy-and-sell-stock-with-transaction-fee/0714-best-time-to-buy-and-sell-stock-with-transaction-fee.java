class Solution {
    public int maxProfit(int[] prices, int fee) {
        int n=prices.length;
        int[][]dp=new int[n+1][2];
        for(int idx=n-1;idx>=0;idx--){
            for(int buy=0;buy<2;buy++){
                int profit=0;
                if(buy==1){
                    int take=-prices[idx]+dp[idx+1][0];
                    int notTake=0+dp[idx+1][1];
                    profit=Math.max(take,notTake);
                }else{
                    int sell=prices[idx]+dp[idx+1][1];
                    int notsell=0+dp[idx+1][0];
                    profit=Math.max(sell-fee,notsell);
                }

                dp[idx][buy]=profit;
            }
        }
        return dp[0][1];
        
    }
//     public int solve(int[]arr,int idx,int buy,int fee,int[][]dp){
//         int n=arr.length;
//         if(idx==n){
//             return 0;
//         }
//         if(dp[idx][buy]!=-1){
//             return dp[idx][buy];
//         }
//         int profit=0;
//         if(buy==1){
//             int take=-arr[idx]+solve(arr,idx+1,0,fee,dp);
//             int notTake=0+solve(arr,idx+1,1,fee,dp);
//              profit= Math.max(take,notTake);
//         }else{
//             int sell=arr[idx]+solve(arr,idx+1,1,fee,dp);
//             int notsell=0+solve(arr,idx+1,0,fee,dp);

//             profit=Math.max(sell-fee,notsell);
//         }
//         return dp[idx][buy]=profit;
//     }
}