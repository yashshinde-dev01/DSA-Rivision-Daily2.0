
class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {

        int n = nums.length;

        Arrays.sort(nums);

        int[] dp = new int[n];
        int[] prev = new int[n];
        for(int i=0;i<n;i++){
            prev[i]=-1;
        }
        int last_idx=0;
        int maxlen=1;

        Arrays.fill(dp, 1);

        for(int i=1;i<n;i++){
            for(int j=0;j<i;j++){
                if(nums[i]%nums[j]==0 && dp[i]<1+dp[j]){
                    prev[i]=j;
                    dp[i]=1+dp[j];
                }
                if(dp[i]>maxlen){
                    maxlen=dp[i];
                    last_idx=i;
                }
            }
        }
        ArrayList<Integer>ans=new ArrayList<>();
        while(last_idx!=-1){
            ans.add(nums[last_idx]);
            last_idx=prev[last_idx];
        }
        return ans;
        
    }
}
