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
        LT_25 next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, LT_25 next) { this.val = val; this.next = next; }
     }
class Solution_19{
    public LT_25 removeNthFromEnd(LT_25 head, int n) {
        LT_25 temp1 = head;
        LT_25 temp2 = head;
        int delay = 0;

        while (delay < n && temp2 != null) {
            temp2 = temp2.next;
            delay++;
        }

        if (temp2 == null) {
            return head.next;
        }

        while (temp2.next != null) {
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        
        temp1.next = temp1.next.next;

        return head;
    }
}