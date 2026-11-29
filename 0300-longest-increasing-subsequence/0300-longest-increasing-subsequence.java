class Solution {
    public int lengthOfLIS(int[] nums) {
        int size=nums.length;
        int[][]dp=new int[nums.length][size+1];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
      return solve(nums,0,-1,dp);  
    }
    public int solve(int[]arr,int idx,int prev,int[][]dp){
        int n=arr.length;
        int temp=prev+1;
        if(idx==n){
            return 0;
        }
        if(dp[idx][temp]!=-1){
            return dp[idx][temp];
        }
        int take=0;
        if(prev==-1|| arr[prev]<arr[idx]){
            take=1+solve(arr,idx+1,idx,dp);
        }
        int not_take=solve(arr,idx+1,prev,dp);
        
        return dp[idx][temp]=Math.max(take,not_take);
    }
}