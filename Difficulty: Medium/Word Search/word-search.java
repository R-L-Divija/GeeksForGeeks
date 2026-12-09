class Solution {
    public boolean v[][];
    public int dir[][]={{0,1},{0,-1},{1,0},{-1,0}};
    public boolean func(int r,int c,int index,char a[][],String w){
        int n=a.length;
        int m=a[0].length;
        
        if(index==w.length())return true;;
        if(r<0||c<0||r>=n||c>=m||v[r][c]||a[r][c]!=w.charAt(index))return false;
        
        v[r][c]=true;
        for(int d[]:dir){
            int nr=r+d[0];
            int nc=c+d[1];
            
            if(func(nr,nc,index+1,a,w))return true;
        }
        v[r][c]=false;
        return false;
    
    }
    public boolean isWordExist(char[][] a, String w) {
        // Code here
        int n=a.length;
        int m=a[0].length;
        v=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(func(i,j,0,a,w))return true;
            }
        }
        return false;
    }
}