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
class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        int n=0;
        ListNode curr = head;
        while(curr.next!=null){
            curr=curr.next;
            n++;
        }
        if(n==0) return head;
        curr.next=head;
        int count = n-k%n;
        ListNode newHead = head;
        while(count>0){
            newHead = newHead.next;
            count--;
        }
        ListNode newTail = newHead;
        newTail.next = null;
        return newHead.next;
        
    }
}