/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        this.data = val;
        this.left = null;
        this.right = null;
    }
}
*/
class Solution {
    public ArrayList<Integer> topView(Node root) {
        // code here
        ArrayList<Integer>ans=new ArrayList<>();
        Map<Integer,Integer>map=new TreeMap<>();
        Queue<Object[]>q=new LinkedList<>();
        q.add(new Object[]{root,0});
        while(!q.isEmpty()){
            int s=q.size();
            while(s-->0){
                Object[]t=q.poll();
                Node node=(Node)t[0];
                int col=(int)t[1];
                
                map.putIfAbsent(col,node.data);
                if(node.left!=null)q.add(new Object[]{node.left,col-1});
                if(node.right!=null)q.add(new Object[]{node.right,col+1});
            }
        }
        for(int e:map.values()){
            ans.add(e);
        }
        return ans;
    }
}