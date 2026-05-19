// import javax.swing.tree.TreeNode;

class ListNode {
     int val;
     ListNode next;
     ListNode() {}
     ListNode(int val) { this.val = val; }
     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }
 
 
//   Definition for a binary tree node.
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
public class LT_109 {
    public TreeNode sortedListToBST(ListNode head) {
         if(head==null){
            return null;
        }
        if(head.next==null){
            return new TreeNode(head.val);
        }
        int arr[]=listToArray(head);
        return BST(arr,0,arr.length-1);
    }
    public TreeNode BST(int[] arr,int left,int right){
        if(left>right){
            return null;
        }
        int mid=left+(right-left)/2;
        // @SuppressWarnings("unused")
        int val=arr[mid];
        TreeNode node=new TreeNode(val);
        node.left=BST(arr, left, mid-1);
        node.right=BST(arr, mid+1, right);
        return node;
    }
    public int[] listToArray(ListNode head){
        int count=0;
        ListNode temp=head;
        while(temp.next!=null){
            count++;
            temp=temp.next;
        }
        int[] arr=new int[count];
        temp=head;
        int idx=0;
        while(temp.next!=null){
            arr[idx++]=temp.val;
            temp=temp.next;
        }
        return arr;
    }
    
}
