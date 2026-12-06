class Solution {
    public int longestStrChain(String[] words) {
        int n=words.length;
        Arrays.sort(words, (a, b) -> a.length() - b.length());
    //     int start=0;
    //     int prev=-1;
    //    return solve(words,start,prev);
     int[]dp=new int[n];
     Arrays.fill(dp,1);
     int maxi=1;
     for(int i=0;i<n;i++){
        for(int j=0;j<i;j++){
            if(predessor(words,j,i)){
                dp[i]=Math.max(1+dp[j],dp[i]);
                maxi=Math.max(maxi,dp[i]);
            }
        }
     }
     return maxi;
     
    }
    // public int solve(String[]words,int idx,int prev){
    //     int n=words.length;
    //     if(idx==n){
    //         return 0;
    //     }
    //     int take=0;
    //     if(prev==-1 || predessor(words,idx,prev)){
    //         take=1+solve(words,idx+1,idx);
    //     }
    //     int not_take=solve(words,idx+1,prev);

    //     return Math.max(take,not_take);
    // }
  public boolean predessor(String[] words, int i, int j) {
    String shorter = words[i];
    String longer = words[j];

    if (longer.length() - shorter.length() != 1) {
        return false;
    }

    int l = 0, m = 0;

    while (l < shorter.length() && m < longer.length()) {
        if (shorter.charAt(l) == longer.charAt(m)) {
            l++;
        }
        m++;
    }

    return l == shorter.length();
}
}