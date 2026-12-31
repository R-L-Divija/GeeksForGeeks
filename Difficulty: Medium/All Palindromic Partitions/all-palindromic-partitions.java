class Solution {
    public static boolean check(String s){
        int l=0;
        int r=s.length()-1;
      
        while(l<=r){
            if(s.charAt(l)!=s.charAt(r))return false;
            l++;
            r--;
        }
        return true;
    }
    public static ArrayList<ArrayList<String>>temp;
    public static  void func(int i,String s,ArrayList<String>ans){
        if(i==s.length()){
            temp.add(new ArrayList<>(ans));
            return ;
        }
        for(int j=i;j<s.length();j++){
            if(check(s.substring(i,j+1))){
                ans.add(s.substring(i,j+1));
                func(j+1,s,ans);
                ans.remove(ans.size()-1);
            }
        }
    }
    public static ArrayList<ArrayList<String>> palinParts(String s) {
        temp=new ArrayList<>();
        ArrayList<String>ans=new ArrayList<>();
        func(0,s,ans);
        return temp;
        
    }
}
