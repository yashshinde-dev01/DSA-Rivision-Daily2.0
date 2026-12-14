class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
         int n=text1.length();
         int m=text2.length();
         String s1=text1;
         String s2=text2;
         int[][]dp=new int[n+1][m+1];
         for(int i=0;i<=m;i++){
            dp[0][i]=0;
         }
         for(int j=0;j<=n;j++){
            dp[j][0]=0;
         }
         for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                char ch1=s1.charAt(i-1);
                char ch2=s2.charAt(j-1);
                if(ch1==ch2){
                    dp[i][j]=1+dp[i-1][j-1];
                }else{
                    dp[i][j]=Math.max(dp[i-1][j],dp[i][j-1]);
                }
            }
         }
         return dp[n][m];
    }
}

// int[][]dp=new int[text1.length()][text2.length()];
//         for(int[]row:dp){
//             Arrays.fill(row,-1);
//         }
//         return solve(text1,text2,0,0,dp);
//     }
//     int solve(String s1,String s2 ,int i,int j,int[][]dp){
//         if(i==s1.length() || j==s2.length()){
//             return 0;
//         }
//         if(dp[i][j]!=-1){
//             return dp[i][j];
//         }
//         if(s1.charAt(i)==s2.charAt(j)){
//             return 1+solve(s1,s2,i+1,j+1,dp);
//         }
//         else{
//             return Math.max(solve(s1,s2,i+1,j,dp),solve(s1,s2,i,j+1,dp));
//         }  