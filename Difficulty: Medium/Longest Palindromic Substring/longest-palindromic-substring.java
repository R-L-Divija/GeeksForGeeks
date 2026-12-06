class Solution {
    public int func(String s,int l,int r){
        while(l>=0&&r<s.length()&&s.charAt(l)==s.charAt(r)){
            l--;
            r++;
        }
        return r-l-1;
    }
    
    public String getLongestPal(String s) {
       int st=0;
       int e=0;
       int max=Integer.MIN_VALUE;
       if(s.length()==1)return s;
       for(int i=0;i<s.length();i++){
           int ol=func(s,i,i);
           int el=func(s,i,i+1);
           max=Math.max(ol,el);
           
           if(max>e-st+1){
               st=i-(max-1)/2;
               e=i+max/2;
           }
       }
        return s.substring(st,e+1);
    }
}