class Solution {
    public int func(int i,int W,int val[],int wt[],int dp[][]){
        if(W<0)return Integer.MIN_VALUE;
        
        if(i==wt.length)return 0;
        if(dp[i][W]!=-1)return dp[i][W];
        int t=val[i]+func(i+1,W-wt[i],val,wt,dp);
        int nt=func(i+1,W,val,wt,dp);
        
        return dp[i][W]=Math.max(t,nt);
    }
    public int knapsack(int W, int val[], int wt[]) {
        // code here
        int dp[][]=new int[wt.length+1][W+1];
        for(int i=0;i<wt.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return func(0,W,val,wt,dp);
    }
}
