
import java.util.PriorityQueue;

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
class Solution_23{
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<Integer> min=new PriorityQueue<>();
        for(ListNode x:lists){
            ListNode temp=x;
            while(temp!=null){
                min.add(temp.val);
                temp=temp.next;
            }
        }
        ListNode dummy=new ListNode(0);
        ListNode current=dummy;
        while(!min.isEmpty()){
            current.next=new ListNode(min.poll());
            current=current.next;
        }
        return dummy.next;
    }
}