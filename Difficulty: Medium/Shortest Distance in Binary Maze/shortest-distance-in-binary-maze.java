class Solution {
    public int shortestPath(int[][] mat, int[] src, int[] dest) {
        // code here
        int n=mat.length;
        int m=mat[0].length;
        
        int dir[][]={{-1,0},{1,0},{0,-1},{0,1}};
        if(mat[src[0]][src[1]]==0|| mat[dest[0]][dest[1]]==0)return -1;
        boolean v[][]=new boolean[n][m];
        Queue<int[]>q=new LinkedList<>();
        q.add(new int[]{src[0],src[1],0});
        v[src[0]][src[1]] = true;
        
        while(!q.isEmpty()){
            int t[]=q.poll();
            int x=t[0];
            int y=t[1];
            int dis=t[2];
            
            if(x==dest[0]&&y==dest[1])return dis;
            
            for(int d[]:dir){
                int nr=x+d[0];
                int nc=y+d[1];
                
                if(nr<0||nr>=n||nc<0||nc>=m)continue;
                
                if(mat[nr][nc]!=0&&v[nr][nc]!=true){
                    q.add(new int[]{nr,nc,dis+1});
                    v[nr][nc]=true;
                }
            }
        }
        return -1;
        }
}