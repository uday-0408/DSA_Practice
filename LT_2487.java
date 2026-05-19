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
class Solution_2487{
    public LT_3217 removeNodes(LT_3217 head) {
        LT_3217 temp=head;
        int flag=0;
        while(temp.next!=null && flag==0){
            boolean findhead=true;
            LT_3217 dummy=temp.next;
            while(dummy!=null){
                if(dummy.val>temp.val){
                    head=temp.next;
                    findhead=false;
                    LT_3217 del=temp;
                    del.next=null;
                    temp=temp.next;
                    break;
                }else{
                    dummy=dummy.next;
                }
            }
            if(findhead){
                flag++;
            }
        }
        temp=head;
        while(temp.next.next!=null){
            boolean deletable=false;
            LT_3217 dummy=temp.next;
            while(dummy!=null){
                if(dummy.val>temp.next.val){
                    deletable=true;
                    LT_3217 del=temp.next;
                    del.next=null;
                    temp.next=temp.next.next;
                    break;
                }else{
                    dummy=dummy.next;
                }
            }
            if(!deletable){
                temp=temp.next;
            }
        }
        return head;
    }
}