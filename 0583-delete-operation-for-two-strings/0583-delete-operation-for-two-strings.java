class Solution {
    public int minDistance(String word1, String word2) {
        int[][]dp=new int[word1.length()][word2.length()];
        for(int[]row:dp){
            Arrays.fill(row,-1);
        }
        return solve(word1,word2,0,0,dp);
    }
    int solve(String text1,String text2,int i,int j,int[][]dp){
        int n=text1.length();
        int m=text2.length();
       if (i == n) {
            return m - j;
        }

        if (j == m) {
            return n - i;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        if(text1.charAt(i)==text2.charAt(j)){
            return solve(text1,text2,i+1,j+1,dp);
        }

        return dp[i][j]=Math.min(1+solve(text1,text2,i+1,j,dp),1+solve(text1,text2,i,j+1,dp));

    }
}