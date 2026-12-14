class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        PriorityQueue<int[]>pq=new PriorityQueue<>((a,b)->b[1]-a[1]);
        for(int num:map.keySet()){
            int[]a={num,map.get(num)};
            pq.add(a);
        }
        int[]ans=new int[k];
        int idx=0;
        while(idx<k){
            ans[idx]=pq.poll()[0];
            idx++;
        }
        return ans;
    }
}
