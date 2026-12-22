class Solution {
    public ArrayList<Integer> prefSum(int[] arr) {
        // code here
        ArrayList<Integer>p=new ArrayList<>();
        int s=0;
        for(int x:arr){
            s+=x;
            p.add(s);
        }
        return p;
    }
}