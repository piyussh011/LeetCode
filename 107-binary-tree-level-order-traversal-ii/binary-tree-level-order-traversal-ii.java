/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
      List<List<Integer>> ans=new ArrayList<>();
      bsf(ans,root);
      return ans; 
    }
    void bsf(List<List<Integer>> ans, TreeNode root){
        if(root==null) return ;
          
        // bsf(ans,root.left,lev++);
        // bsf(ans,root.right,lev++);

        Queue<TreeNode> q=new LinkedList<>();
         Stack<List<Integer>> st=new Stack<>();
        q.add(root);
        while(!q.isEmpty()){
            int size=q.size();
          
           List<Integer> ad=new LinkedList<>();
           for(int i=0;i<size;i++){
               TreeNode x=q.remove();

               ad.add(x.val);
               if(x.left!=null) {
                q.add(x.left);
               } 
               if(x.right!=null) {
                q.add(x.right);
               } 

           }
           st.push(ad);
        }
        while(st.size()>0){
            ans.add(st.pop());
        }
    }
}