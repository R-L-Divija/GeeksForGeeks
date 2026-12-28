class Solution {
    public int countSquare(int[][] mat, int x) {
        // code here
        int n=mat.length;
        int m=mat[0].length;
        int ps[][]=new int[n+1][m+1];
        
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                ps[i][j]=mat[i-1][j-1]+ps[i-1][j]+ps[i][j-1]-ps[i-1][j-1];
            }
        }
        int c1=0;
       for(int k=1;k<=Math.min(n,m);k++){
           for(int i=0;i+k<=n;i++){
              for(int j=0;j+k<=m;j++){
                
                int r=i+k;
                int c=j+k;
                int s=ps[r][c]-ps[i][c]-ps[r][j]+ps[i][j];
                
                if(s==x)c1++;
            }
        }
       }
        return c1;
    }
}