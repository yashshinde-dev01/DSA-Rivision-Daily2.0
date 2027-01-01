class Solution {
    public int majorityElement(int[] nums) {
       int N=nums.length;
       int limit=N/2;
       for(int i=0;i<N;i++){
        int temp=0;
        for(int j=0;j<N;j++){
            if(nums[i]==nums[j]){
                temp++;
            }
        }
        if(temp>limit){
            return nums[i];
        }
       } 
       return -1;
    }
}