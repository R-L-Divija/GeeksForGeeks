class Solution {
    public int findKRotation(int a[]) {
        // Code here
        int l=0;
        int r=a.length-1;
        while(l<r){
            int m=l+(r-l)/2;
            if(a[m]>a[r])l=m+1;
            else r=m;
        }
        return l;
    }
}