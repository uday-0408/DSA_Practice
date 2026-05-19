
import java.lang.classfile.components.ClassPrinter;
import java.util.HashSet;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
 class ListNode {
         int val;
         ListNode next;
         ListNode() {}
         ListNode(int val) { this.val = val; }
         ListNode(int val, ListNode next) { this.val = val; this.next = next; }
     }
class Solution_3217{
    public ListNode modifiedList(int[] nums, ListNode head) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            hs.add(nums[i]);
        }
        ListNode dummy=new ListNode(0);
        int flag=0;
        if(!hs.contains(head.val)){
            dummy.next=head;
            flag=1;
        }
        while(head.next!=null && flag==0){
            if(!hs.contains(head.next.val)){
                dummy.next=head.next;
                flag=1;
                head=head.next;
            }
            else{
                ListNode del=head;
                head=head.next;
                del.next=null;
            }
        }
        ListNode temp=head;
        while(temp.next!=null){
            if(hs.contains(temp.next.val)){
                ListNode del=temp.next;
                temp.next=temp.next.next;
                del.next=null;
            }else{
                temp=temp.next;
            }
        }
        return dummy.next;
    }
}