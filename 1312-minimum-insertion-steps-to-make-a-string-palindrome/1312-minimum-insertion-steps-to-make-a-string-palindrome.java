class Solution {
    public int minInsertions(String s) {
       int n=s.length();
        int[][]dp=new int[n][n];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        int lps= solve(s,0,n-1,dp);
        return n-lps;
    }
     int solve(String s ,int i,int j,int[][]dp){
        if(i>j){
            return 0;
        }
        if(i==j){
            return 1;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
            return dp[i][j]=2+solve(s,i+1,j-1,dp);
        }else{
            return dp[i][j]=Math.max(solve(s,i+1,j,dp),solve(s,i,j-1,dp));
        }
    }
}

// int[][]dp=new int[s.length()][s.length()];
//         for(int[]row:dp){
//             Arrays.fill(row,-1);
//         }
//        return solve(s,0,s.length()-1,dp); 
//     }
//     int solve(String s ,int i,int j,int[][]dp){
//         if(i>j){
//             return 0;
//         }
//         if(dp[i][j]!=-1){
//             return dp[i][j];
//         }
//         if(s.charAt(i)==s.charAt(j)){
//             return solve(s,i+1,j-1,dp);
//         }
//         int one= 1+solve(s,i+1,j,dp);
//         int two=1+solve(s,i,j-1,dp);

//         return dp[i][j]=Math.min(one,two);