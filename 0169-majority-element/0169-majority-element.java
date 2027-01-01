class Solution {
    public int majorityElement(int[] nums) {
       int N=nums.length;
       int limit=N/2;
       int candi=0;
       int cnt=0;
       for(int i=0;i<N;i++){
        if(cnt==0){
            candi=nums[i];
        }
        if(nums[i]==candi){
            cnt++;
        }else{
            cnt--;
        }
       }
       return candi;
    }
}