class Solution {
    public static int[] productExceptSelf(int arr[]) {
        // code here
        int n=arr.length;
        int ans[]=new int[n];
        
        int p=1;
        ans[0]=1;
        for(int i=0;i<n;i++){
           
            ans[i]=p;
            p*=arr[i];
        }
        int s=1;
        for(int i=n-1;i>=0;i--){
            ans[i]*=s;
            s*=arr[i];
        }
        return ans;
    }
}
