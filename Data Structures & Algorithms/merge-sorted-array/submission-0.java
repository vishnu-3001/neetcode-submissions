class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[]ans=new int[m+n];
        int idx=0,l=0,r=0;
        while(idx<m+n){
            int a=l<m?nums1[l]:Integer.MAX_VALUE;
            int b=r<n?nums2[r]:Integer.MAX_VALUE;
            if(a<b){
                ans[idx++]=a;
                l++;
            }
            else if(a>b){
                ans[idx++]=b;
                r++;
            }
            else{
                ans[idx++]=a;
                ans[idx++]=b;
                l++;
                r++;
            }
        }
        idx=0;
        for(int num:ans){
            nums1[idx++]=num;
        }
    }
}