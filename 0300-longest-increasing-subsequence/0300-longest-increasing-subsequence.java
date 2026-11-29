class Solution {
    public int lengthOfLIS(int[] nums) {
        int size=nums.length;
        int[][]dp=new int[size+1][size+1];
        for(int j=0;j<=size;j++){
            dp[size][j]=0;
        }
        for(int idx=size-1;idx>=0;idx--){
            for(int prev=idx-1;prev>=-1;prev--){
                 int take=0;
            if(prev==-1|| nums[prev]<nums[idx]){
            take=1+dp[idx+1][idx+1];
        }
        int not_take=dp[idx+1][prev+1];
        
        dp[idx][prev+1]=Math.max(take,not_take);
            }
        }  
        return dp[0][0] ;   
    }
    // public int solve(int[]arr,int idx,int prev,int[][]dp){
    //     int n=arr.length;
    //     int temp=prev+1;
    //     if(idx==n){
    //         return 0;
    //     }
    //     if(dp[idx][temp]!=-1){
    //         return dp[idx][temp];
    //     }
        // int take=0;
        // if(prev==-1|| arr[prev]<arr[idx]){
        //     take=1+solve(arr,idx+1,idx,dp);
        // }
        // int not_take=solve(arr,idx+1,prev,dp);
        
        // return dp[idx][temp]=Math.max(take,not_take);
    // }
}