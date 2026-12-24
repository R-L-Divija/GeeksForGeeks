class Solution {
    int majorityElement(int arr[]) {
        // code here
        int c=0;
        int e=0;
        
        for(int x:arr){
            if(c==0){
                e=x;
                c=1;
            }
            else if(x==e)c++;
            else c--;
        }
        
        c=0;
        for(int x:arr) if(x==e)c++;
        if(c>arr.length/2)return e;
        return -1;
    }
}