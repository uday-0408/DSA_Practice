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
class LT_25 {
         int val;
         ListNode next;
         LT_25() {}
         LT_25(int val) { this.val = val; }
         LT_25(int val, ListNode next) { this.val = val; this.next = next; }
     }
class Solution_25{
    public ListNode reverseKGroup(ListNode head, int k) {
        
    }
    

    ListNode reverse(ListNode head, int k){
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = curr.next;
        int count = 0;
        while (curr != null && count < k) {
            curr.next=prev;
            if(prev.next==curr){
                prev.next=null;
            }
            prev = curr;
            curr = next;
            next = next.next;
            count++;
        }
        if (count == k) {
            head.next = reverse(head.next, k);
        }
        else{
            head.next = next;
        }
        return prev;
    }
}