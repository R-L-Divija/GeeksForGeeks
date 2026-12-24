class Solution {
    public static String minWindow(String s, String p) {
        if(s.length()<p.length())return "";
        HashMap<Character,Integer>map=new HashMap<>();
        
        for(char x:p.toCharArray()){
            map.put(x,map.getOrDefault(x,0)+1);
        }
        int l=0;
        int count=0;
        int min=Integer.MAX_VALUE;
        int st=-1;
        
        for(int r=0;r<s.length();r++){
            char ch=s.charAt(r);
            
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)-1);
                if(map.get(ch)>=0)count++;
            }
            while(count==p.length()){
                if(r-l+1<min){
                    min=r-l+1;
                    st=l;
                }
                char lc=s.charAt(l);
                
                if(map.containsKey(lc)){
                    map.put(lc,map.get(lc)+1);
                    if(map.get(lc)>0)count--;
                }
                l++;
            }
        }
     return min==Integer.MAX_VALUE?"":s.substring(st,st+min);
        
    }
}