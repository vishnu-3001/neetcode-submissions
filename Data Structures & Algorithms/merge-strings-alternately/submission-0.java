class Solution {
    public String mergeAlternately(String s1, String s2) {
        StringBuilder ans=new StringBuilder();
        int l=0,r=0;
        while(l!=s1.length()&&r!=s2.length()){
            ans.append(s1.charAt(l++));
            ans.append(s2.charAt(r++));
        }
        while(l!=s1.length()){
            ans.append(s1.charAt(l++));
        }
        while(r!=s2.length()){
            ans.append(s2.charAt(r++));
        }
        return ans.toString();
    }
}