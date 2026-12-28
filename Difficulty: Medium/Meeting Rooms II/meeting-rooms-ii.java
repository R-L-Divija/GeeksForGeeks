class Solution {
    public int minMeetingRooms(int[] s, int[] e) {
        // code here
        Arrays.sort(s);
        Arrays.sort(e);
       
       int i=0;
       int j=0;
       int p=0;
      int max=Integer.MIN_VALUE;
       while(i<s.length &&j<e.length){
           if(s[i]<e[j]){
             p++;
             i++;
           }else{
               p--;
               j++;
           }
           max=Math.max(max,p);
         
       }
       return max;
    }
}
