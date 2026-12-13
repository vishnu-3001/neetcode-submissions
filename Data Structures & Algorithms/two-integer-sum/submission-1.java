class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<Integer,Integer>();
        for(int i=0;i<nums.length;i++){
            if(map.keySet().contains(target-nums[i])){
                int[]a={map.get(target-nums[i]),i};
                return a;
            }
            else{
                map.put(nums[i],i);
            }
        }
        return new int[2];
    }
}
