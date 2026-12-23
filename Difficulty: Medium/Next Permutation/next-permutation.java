class Solution {
    
    void func(int arr[],int l,int r){
        while(l<=r){
            int t=arr[l];
            arr[l]=arr[r];
            arr[r]=t;
            l++;
            r--;
        }
    }
    void nextPermutation(int[] arr) {
      
        int n=arr.length;
          int i=n-2;
        while(i>=0 && arr[i]>=arr[i+1])i--;
        
        int j=n-1;
        if(i>=0){
            while(arr[j]<=arr[i])j--;
            
            int t=arr[i];
            arr[i]=arr[j];
            arr[j]=t;
            
        }
        
        int l=i+1;
        int r=n-1;
        
       func(arr,l,r);
        
        
        
    }
}