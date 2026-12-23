/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node mergeKLists(Node[] arr) {
        // code here
        PriorityQueue<Node>pq=new PriorityQueue<>((a,b)->a.data-b.data);
        for(Node x:arr){
            if(x!=null){
                pq.add(x);
            }
        }
        Node dummy=new Node(0);
        Node tail=dummy;
        
        while(!pq.isEmpty()){
            Node t=pq.poll();
            tail.next=t;
            tail=tail.next;
            
            if(t.next!=null){
                pq.add(t.next);
            }
        }
        tail=tail.next;
        return dummy.next;
    }
}