class Solution {
    public int minInsertions(String s) {
        int[][]dp=new int[s.length()][s.length()];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
       return solve(s,0,s.length()-1,dp); 
    }
    int solve(String s ,int i,int j,int[][]dp){
        if(i>j){
            return 0;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(s.charAt(i)==s.charAt(j)){
            return solve(s,i+1,j-1,dp);
        }
        int one= 1+solve(s,i+1,j,dp);
        int two=1+solve(s,i,j-1,dp);

        return dp[i][j]=Math.min(one,two);
    }
}