class Solution {
    public int minSubsets(int[] arr) {
        // code here
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:arr){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int c=0;
        for(int x:arr){
            c=Math.max(c,map.get(x));
        }
        return c;
    }
}