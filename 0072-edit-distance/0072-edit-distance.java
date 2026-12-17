class Solution {
    public int minDistance(String word1, String word2) {
       int m=word1.length();
       int n=word2.length();
       int[][]dp=new int[m+1][n+1];

       for(int i=0;i<=m;i++){
        dp[i][0]=i;
       }
       for(int j=1;j<=n;j++){
        dp[0][j]=j;
       }
       for(int i=1;i<=m;i++){
        for(int j=1;j<=n;j++){
            if(word1.charAt(i-1)==word2.charAt(j-1)){
                dp[i][j]=dp[i-1][j-1];
            }else{
                dp[i][j]=1+Math.min(dp[i][j-1],Math.min(dp[i-1][j],dp[i-1][j-1]));
            }
        }
       }
       return dp[m][n];
    }
}
//  int[][]dp=new int[word1.length()][word2.length()];
//         for(int[]row:dp){
//             Arrays.fill(row,-1);
//         }
//         return solve(word1,word2,0,0,dp);
//     }
//     public int solve(String s1,String s2,int i,int j,int[][]dp){
//         if(i==s1.length()){
//             return s2.length()-j;
//         }
//         if(j==s2.length()){
//             return s1.length()-i;
//         }
//         if(dp[i][j]!=-1){
//             return dp[i][j];
//         }

//         if(s1.charAt(i)==s2.charAt(j)){
//             return dp[i][j]=solve(s1,s2,i+1,j+1,dp);
//         }else{
//             int insert = 1 + solve(s1,s2,i,j+1,dp);
//             int delete = 1 + solve(s1,s2,i+1,j,dp);
//             int replace = 1 + solve(s1,s2,i+1,j+1,dp);

//         return dp[i][j]=Math.min(insert, Math.min(delete, replace));
//         }