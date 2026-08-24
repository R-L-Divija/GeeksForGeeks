/* Node Structure
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */

class Solution {
    public boolean isL(Node root){
        return root.left==null&&root.right==null;
    }
    public void aleft(Node root,ArrayList<Integer>ans){
        Node temp=root.left;
        while(temp!=null){
        if(!isL(temp))ans.add(temp.data);
        if(temp.left!=null)temp=temp.left;
        else temp=temp.right;}
    }
    public void aright(Node root,ArrayList<Integer>ans){
        Node temp=root.right;
        Stack<Integer>st=new Stack<>();
        while(temp!=null){
        if(!isL(temp))st.push(temp.data);
        if(temp.right!=null)temp=temp.right;
        else temp=temp.left;
        }
        while(!st.isEmpty()){
            ans.add(st.pop());
        }
    }
    public void aleaf(Node root,ArrayList<Integer>ans){
        Node temp=root;
        if(isL(root)){
            ans.add(root.data);
            return;
        }
          if(temp.left!=null)aleaf(temp.left,ans);
        if(temp.right!=null)aleaf(temp.right,ans);
      
        
    }
    public ArrayList<Integer> boundaryTraversal(Node root) {
        ArrayList<Integer>ans=new ArrayList<>();
        if(!isL(root))ans.add(root.data);
        aleft(root,ans);
        aleaf(root,ans);
        aright(root,ans);
        return ans;
    }
}