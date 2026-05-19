
// Definition for singly-linked list.

class ListNode {

    int val;
    ListNode next;

    ListNode(int x) {
        val = x;
        next = null;
    }
}

public class LT_142 {

    // Build a linked list from an int[] and return the head.
    public static ListNode fromIntList(int[] vals) {
        if (vals == null || vals.length == 0) {
            return null;
        }
        ListNode head = new ListNode(vals[0]);
        ListNode cur = head;
        for (int i = 1; i < vals.length; i++) {
            cur.next = new ListNode(vals[i]);
            cur = cur.next;
        }
        return head;
    }

    // Print the linked list starting from head. Uses " -> " between nodes.
    public static void printList(ListNode head) {
        StringBuilder sb = new StringBuilder();
        ListNode cur = head;
        while (cur != null) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(cur.val);
            cur = cur.next;
        }
        System.out.println(sb.toString());
    }

    public ListNode detectCycle(ListNode head) {
        ListNode temp = head;
        ListNode fast = head;
        ListNode slow = head;
        int pos = 0;
        while (slow.next != null && fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                ListNode ptr = head;
                while (ptr != slow) {
                    ptr = ptr.next;
                    slow = slow.next;
                }
                return ptr;
            }
            pos++;
        }
        return null;
    }
    public static void main(String[] args) {
        // Example usage: build from int[] and print
        int[] nums = {1, 2, 3, 4, 5};
        ListNode head = fromIntList(nums);
        printList(head);

    }

}
