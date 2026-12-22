class Solution {
    public ArrayList<Integer> diffArray(int[] arr, int[][] opr) {
        // code here
        ArrayList<Integer>p=new ArrayList<>();
        int n=arr.length;
        int diff[]=new int[n];
        
        for(int i=0;i<opr.length;i++){
            int x=opr[i][0];
            int y=opr[i][1];
            int z=opr[i][2];
            
                diff[x]+=z;
                if(y+1<n){
                diff[y+1]-=z;
                    
                }
            
        }
        for(int i=1;i<arr.length;i++){
            diff[i]=diff[i-1]+diff[i];
        }
        for(int i=0;i<arr.length;i++){
            p.add(diff[i]+arr[i]);
        }
        return p;
    }
}
