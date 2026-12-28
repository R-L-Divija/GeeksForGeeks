class Solution {
    public int minPlatform(int arr[], int dep[]) {
        //  code here
       Arrays.sort(arr);
       Arrays.sort(dep);
       int n=arr.length;
       int i=0;
       int j=0;
       int max=0;
       int p=0;
       
       while(i<n&&j<n){
           if(arr[i]<=dep[j]){
              p++; 
              i++;
           }else{
               p--;
               j++;
           }
           max=Math.max(max,p);
       }
       
        return max;
    }
}
