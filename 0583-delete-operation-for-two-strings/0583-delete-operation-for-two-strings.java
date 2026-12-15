class Solution {
    public int minDistance(String word1, String word2) {
        int lcs=solve(word1,word2);
        return (word1.length()-lcs)+(word2.length()-lcs);
    }
    int solve(String text1,String text2){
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

//  int solve(String text1,String text2,int i,int j,int[][]dp){
//         int n=text1.length();
//         int m=text2.length();
//        if (i == n) {
//             return m - j;
//         }

//         if (j == m) {
//             return n - i;
//         }
//         if(dp[i][j]!=-1){
//             return dp[i][j];
//         }
//         if(text1.charAt(i)==text2.charAt(j)){
//             return solve(text1,text2,i+1,j+1,dp);
//         }

//         return dp[i][j]=Math.min(1+solve(text1,text2,i+1,j,dp),1+solve(text1,text2,i,j+1,dp));

//     }