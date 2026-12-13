class Solution {
    class Node{
        Node[] a;
        int b;
        boolean word;
        public Node(){
            a=new Node[26];
            b=0;
            word=false;
        }        
    }
    public String longestCommonPrefix(String[] strs) {
        Node root=new Node();
        Node cur=root;
        for(String s:strs){
            for(int i=0;i<s.length();i++){
                char ch=s.charAt(i);
                if(cur.a[ch-'a']==null){
                    cur.a[ch-'a']=new Node();
                }
                cur.b++;
                cur=cur.a[ch-'a'];
            }
            cur.word=true;
            cur=root;
        }
        String ans="";
        cur=root;
        while(!cur.word && cur.b==strs.length){
            int cnt=0,idx=-1;
            for(int i=0;i<26;i++){
                if(cur.a[i]!=null){
                    cnt++;
                    idx=i;
                }
            }
                if(cnt!=1){
                    break;
                }
                ans+=(char)('a'+idx);
                cur=cur.a[idx];
        }
        return ans;
    }
}