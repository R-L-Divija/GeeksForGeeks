class Solution {

    ArrayList<String> temp;

    public void func(int i,String s,String ans){

        int n=s.length();
        if(i==n){
            temp.add(ans);
            return;
        }
        func(i+1,s,ans+" "+s.charAt(i));
func(i+1,s,ans+s.charAt(i));
    }

    public ArrayList<String> permutation(String s){

        temp=new ArrayList<>();
        func(1,s,""+s.charAt(0));
        return temp;
    }
}