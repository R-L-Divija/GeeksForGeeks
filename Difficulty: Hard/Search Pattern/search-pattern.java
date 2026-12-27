class Solution {
    ArrayList<Integer> search(String pat, String txt) {
        // code here
        ArrayList<Integer>ans=new ArrayList<>();
        int l=0;
        int j=1;
        //building LPS
        int m=pat.length();
        int n=txt.length();
        int lps[]=new int[m];
        
        while(j<m){
            if(pat.charAt(l)==pat.charAt(j)){
                l++;
                lps[j]=l;
                j++;
            }else{
                if(l!=0){
                    l=lps[l-1];
                }else{
                    lps[j]=0;
                    j++;
                }
            }
        }
        //search pattern
        int i=0;
        j=0;
        while(i<n){
            if(txt.charAt(i)==pat.charAt(j)){
                i++;
                j++;
            }
            if(j==m){
                ans.add(i-j);
                j=lps[j-1];
            }
            else if(i<n && txt.charAt(i)!=pat.charAt(j)){
                if(j!=0)j=lps[j-1];
                else i++;
            }
        }
        return ans;
    }
}