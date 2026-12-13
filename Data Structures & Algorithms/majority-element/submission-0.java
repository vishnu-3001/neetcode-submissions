class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            int b=map.getOrDefault(num,0);
            map.put(num,b+1);
            if(map.get(num)==(nums.length/2)+1){
                return num;
            }
        }
        return -1;
    }
}