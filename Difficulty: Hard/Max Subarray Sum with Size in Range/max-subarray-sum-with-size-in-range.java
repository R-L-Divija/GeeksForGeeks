class Solution {
    public int maxSubarrSum(int[] arr, int a, int b) {
        // code here
         TreeMap<Long,Integer>map=new TreeMap<>();
         long max=Long.MIN_VALUE;
        long p[]=new long[arr.length+1];
         
         int n=arr.length;
         
         for(int i=1;i<=n;i++){
             p[i]=p[i-1]+arr[i-1];
         }
         
         for(int i=a;i<=n;i++){
             
             long x=p[i-a];
             
             map.put(x,map.getOrDefault(x,0)+1);
             
             int y=i-b-1;
             
             if(y>=0){
                 long v=p[y];
                 map.put(v,map.get(v)-1);
                 if(map.get(v)==0)map.remove(v);
             }
             
             long min=map.firstKey();
             max=Math.max(max,p[i]-min);
         }
         
         return (int)max;
    }
}