class Solution {
    public int kBitFlips(int[] arr, int k) {
        // code here
        Queue<Integer>q=new LinkedList<>();
        int c=0;
        for(int i=0;i<arr.length;i++){
            if(!q.isEmpty() && q.peek()+k<=i)q.poll();
            
            if(q.size()%2==0){
                if(arr[i]==0){
                    if(i+k>arr.length)return -1;
                    c++;
                    q.add(i);
                }
            }else{
                if(arr[i]==1){
                    if(i+k>arr.length)return -1;
                    c++;
                    q.add(i);
                }
            }
        }
        return c;
    }
}
