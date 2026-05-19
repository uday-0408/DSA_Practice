import java.util.ArrayList;
import java.util.List;

class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
 }
public class LT_144 {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> ans=new ArrayList<>();
        addingNodes(root, ans);
        return ans;
    }

    public void addingNodes(TreeNode root,List<Integer> ans){
        if(root==null) return;
        ans.add(root.val);
        addingNodes(root.left,ans);
        addingNodes(root.right,ans);
    }
}
