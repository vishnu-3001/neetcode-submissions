class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>>map=new HashMap<>();
        for(String s:strs){
            char[]a=s.toCharArray();
            Arrays.sort(a);
            String str=new String(a);
            if(!map.containsKey(str)){
                map.put(str,new ArrayList<>());
            }
            map.get(str).add(s);
        }
        List<List<String>>ans=new ArrayList<>();
        for(String str:map.keySet()){
            ans.add(map.get(str));
        }
        return ans;
    }
}
