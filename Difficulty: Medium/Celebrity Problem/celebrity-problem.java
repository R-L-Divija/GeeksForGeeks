class Solution {
    public int celebrity(int mat[][]) {
        // code here
        int n=mat.length;
        int m=mat[0].length;
        
        for(int i=0;i<n;i++){
            int c=0;
            for(int j=0;j<m;j++){
                if(i!=j){
                    c+=mat[i][j];
                }
                
            }
            if(c!=0)continue;
            boolean f=true; //f-->knownby all
            for(int j=0;j<n;j++){
                if(j!=i && mat[j][i]==0){
                    f=false;
                    break;
                    
                }
            }
            if(f)return i;
        }
        
        return -1;
    }
}