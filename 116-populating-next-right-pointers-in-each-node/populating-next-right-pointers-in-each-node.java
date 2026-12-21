/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root==null) return root;
        if(root.left==null) return root;

        root.left.next=root.right;

        if(root.next!=null){
           root.right.next=root.next.left; 
        }
        connect(root.left);
        connect(root.right);

        // // Node prev=null;
        // // Node curr=root;
        // // Node frt=null;
        // Queue<Node> q=new LinkedList<>();
        // q.add(root);
        // while(q.size()>0){
        //     int size=q.size();
            
        //    for(int i=0;i<size;i++){
        //            Node x=q.remove();
        //             // curr=x;
        //             if(i<size-1) x.next=q.peek();
        //             // frt=q.remove();
        //             if(x.left!=null){
        //                 q.add(x.left);
        //             }
        //             if(x.right!=null){
        //                 q.add(x.right);
        //             }
        //         }
        //         //    x.next=frt;
        //             // prev=curr;
        // }
        
        return root;
    }
}