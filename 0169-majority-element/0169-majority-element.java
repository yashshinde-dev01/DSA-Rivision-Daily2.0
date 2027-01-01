class Solution {
    public int majorityElement(int[] nums) {
       int N=nums.length;
       int limit=N/2;
       HashMap<Integer,Integer>map=new HashMap<>();
       for(int num:nums){
        map.put(num,map.getOrDefault(num,0)+1);
       }
       for(Integer key:map.keySet()){
        if(map.get(key)>limit){
            return key;
        }
       }
       return -1;
    }
}