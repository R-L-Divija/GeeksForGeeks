class Solution {
    static String decodedString(String s) {
        // code here
        Deque<Integer>dq1=new ArrayDeque<>();
        Deque<StringBuilder>dq2=new ArrayDeque<>();
        
        int n=0;
        StringBuilder c=new StringBuilder();
        
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            
            if(Character.isDigit(ch)){
                n=n*10+(ch-'0');
            }
            else if(ch=='['){
                dq1.push(n);
                dq2.push(c);
                c=new StringBuilder();
                n=0;
            }
            else if(ch==']'){
                int q1=dq1.poll();
                StringBuilder q2=dq2.poll();
                String s1=c.toString();
                c=q2;
                int j=q1;
                while(j-->0){
                    c.append(s1);
                    
                }
            }
            else c.append(ch);
        }
        return c.toString();
    }
}