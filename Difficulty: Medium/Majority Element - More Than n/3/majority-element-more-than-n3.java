class Solution {
    public ArrayList<Integer> findMajority(int[] arr) {
        
        ArrayList<Integer>p=new ArrayList<>();
        int c1=0;
        int c2=0;
        int n1=0;
        int n2=0;
        
        for(int i=0;i<arr.length;i++){
            if(n1==0 &&arr[i]!=c2){
                c1=arr[i];
                n1++;
                
            }
            else if(n2==0&&arr[i]!=c1){
                c2=arr[i];
                n2++;
            }
            else if(arr[i]==c1){
                n1++;
            }
           else if(arr[i]==c2){
                n2++;
            }
            else{
                n1--;
                n2--;
            }
        }
        
         n1=0;
         n2=0;
        for(int x:arr){
            if(x==c1)n1++;
            else if(x==c2)n2++;
        }
        if(n1>arr.length/3)p.add(c1);
        if(n2>arr.length/3)p.add(c2);
        
        Collections.sort(p);
        return p;
        
        
    }
}