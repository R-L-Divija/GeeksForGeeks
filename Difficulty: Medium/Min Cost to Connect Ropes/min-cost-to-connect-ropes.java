class Solution {
    public int minCost(int[] arr) {
        // code here
        PriorityQueue<Integer>pq=new PriorityQueue<>((a,b)->a-b);
        
        for(int x:arr){
            pq.add(x);
        }
        int s1=0;
        while(pq.size()>1){
            int x=pq.poll();
            int y=pq.poll();
            int s=x+y;
            pq.add(s);
            s1+=s;
        }
            return s1;
        
    }
}