class Solution {
    public int func(int i,int s,int tar,int val[],int wt[],int dp[][]){
        if(s==tar||i==val.length)return 0;
       if(dp[i][s]!=-1)return dp[i][s];
        
        int t=Integer.MIN_VALUE;
        if(s<=tar-wt[i]){
         t=val[i]+func(i,s+wt[i],tar,val,wt,dp);
        
            }
        
        int nt=func(i+1,s,tar,val,wt,dp);
        return dp[i][s]=Math.max(t,nt);
        
    }
    public int knapSack(int val[], int wt[], int W) {
        int dp[][]=new int[val.length][W+1];
        for(int i=0;i<val.length;i++){
            Arrays.fill(dp[i],-1);
        }
        int ans=func(0,0,W,val,wt,dp);
        return (ans!=Integer.MIN_VALUE)?ans:0;
        
    }
}