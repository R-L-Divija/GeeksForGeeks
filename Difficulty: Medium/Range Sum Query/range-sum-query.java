class Solution {
    public ArrayList<Integer> querySum(int[] arr, int[][] q) {
        int n=arr.length;
        int p[]=new int[n];
        ArrayList<Integer>pq=new ArrayList<>();
        //build prefix sum
        p[0]=arr[0];
        for(int i=1;i<n;i++){
            p[i]=p[i-1]+arr[i];
        }
        
        for(int i=0;i<q.length;i++){
            int l=q[i][0];
            int r=q[i][1];
            
            int x=l-1;
            int y=r-1;
            
            if(x==0)pq.add(p[y]);
            else pq.add(p[y]-p[x-1]);
        }
        
        
        return pq;
        
    }
}