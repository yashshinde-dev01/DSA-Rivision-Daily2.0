class Solution {
    public int longestPalindromeSubseq(String s) {
        String rev=new StringBuilder(s).reverse().toString();
        int n=s.length();
         int m=rev.length();
         String s1=s;
         String s2=rev;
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