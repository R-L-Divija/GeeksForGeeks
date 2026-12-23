class Solution {
    
    public void func(int a[],int l,int r){
        while(l<r){
            int t=a[l];
            a[l]=a[r];
            a[r]=t;
            l++;
            r--;
        }
    }
    public void rotateArr(int arr[], int d) {
        // code here
        int n=arr.length;
        d%=n;
        func(arr,d,n-1);
        func(arr,0,d-1);
        func(arr,0,n-1);
        
        
        
    }
}