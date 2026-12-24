class Solution {
    public boolean sameFreq(String s) {
        // code here
        int ch[]=new int[26];
        for(char c:s.toCharArray()){
            ch[c-'a']++;
        }
        Arrays.sort(ch);
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int x:ch){
            if(x!=0){
            map.put(x,map.getOrDefault(x,0)+1);
            }
        }
        if(map.size()==1)return true;
        if(map.size()>2)return false;
        
        
       int max=Integer.MIN_VALUE;
       int min=Integer.MAX_VALUE;
       int mxc=0;
       int mnc=0;
       for(Map.Entry<Integer,Integer>e:map.entrySet()){
           int freq=e.getKey();
           int count=e.getValue();
           
           if(freq>max){
               max=freq;
               mxc=count;
           }
           
           if(freq<min){
               min=freq;
               mnc=count;
           }
       }
        if(min==1 && mnc==1)return true;
        if(max-min==1 && mxc==1)return true;
        return false;
    }
}