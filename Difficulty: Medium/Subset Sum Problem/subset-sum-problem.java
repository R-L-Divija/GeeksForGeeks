class Solution {
    static boolean func(int i,int s,int a[],int t){
         if(s==t)return true;
        if(s>t||i==a.length){
          
            return false;
        }
        if(func(i+1,s+a[i],a,t))return true;
        if(func(i+1,s,a,t))return true;
        return false;
    }
    static boolean isSubsetSum(int arr[], int sum) {
      return (func(0,0,arr,sum));
     
        
    }
}