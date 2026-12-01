
class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {

        int n = nums.length;

        Arrays.sort(nums);

        int[] dp = new int[n];
        int[] prev = new int[n];

        Arrays.fill(dp, 1);

        // Initially, every element is its own parent
        for(int i = 0; i < n; i++) {
            prev[i] = i;
        }

        int maxLen = 1;
        int lastIndex = 0;

        // DP
        for(int i = 0; i < n; i++) {

            for(int j = 0; j < i; j++) {

                if(nums[i] % nums[j] == 0 &&
                   dp[j] + 1 > dp[i]) {

                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }

            if(dp[i] > maxLen) {
                maxLen = dp[i];
                lastIndex = i;
            }
        }

        // Reconstruct the subset
        List<Integer> ans = new ArrayList<>();

        while(prev[lastIndex] != lastIndex) {

            ans.add(nums[lastIndex]);
            lastIndex = prev[lastIndex];
        }

        ans.add(nums[lastIndex]);

        return ans;
    }
}
