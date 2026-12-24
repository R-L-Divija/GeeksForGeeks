class Solution {
    public ArrayList<Integer> rangeSumQueries(int[] arr, int[][] q) {
        // code here
        ArrayList<Integer>p=new ArrayList<>();
        int n=arr.length;
         int ps[]=new int[n];
         ps[0]=arr[0];
         for(int i=1;i<n;i++){
             ps[i]=arr[i]+ps[i-1];
         }
         for(int i=0;i<q.length;i++){
             int x=q[i][0];
             int y=q[i][1];
             int z=q[i][2];
             
             if(x==1){
                 if(y==0)p.add(ps[z]);
                 else p.add(ps[z]-ps[y-1]);
             }else{
              int dif=z-arr[y];
              arr[y]=z;
                for(int j = y; j < n; j++) {

                                    if(j == 0)
                                        ps[j] = arr[j];
                                    else
                                        ps[j] = ps[j-1] + arr[j];
                                }

                
                //p.add(ps[arr.length-1]);
                 
             }
         }
         return p;
    }
}