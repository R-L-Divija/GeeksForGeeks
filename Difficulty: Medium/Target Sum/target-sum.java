class Solution {
    public int func(int i,int s,int arr[],int t,int dp[][],int sum){
        if(arr.length==i){
            if(s==t)return 1;
            return 0;
        }
        if(dp[i][s+sum]!=-1)return dp[i][s+sum];
       int ta= func(i+1,s+arr[i],arr,t,dp,sum);
       int nt= func(i+1,s-arr[i],arr,t,dp,sum);
       return dp[i][s+sum]=ta+nt;
    }
    public int totalWays(int[] arr, int target) {
        int sum=0;
        for(int x:arr){
            sum+=x;
        }
        if(target>sum||target<-sum)return 0;
        int dp[][]=new int[arr.length][2*sum+1];
        for(int i=0;i<arr.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(0,0,arr,target,dp,sum);
    }
}