
//  Definition for singly-linked list.
// import java.security.cert.TrustAnchor;
class ListNode {

    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class LT_234 {

    public boolean isPalindrome(ListNode head) {
        ListNode fast = head;
        ListNode slow = head;
        boolean b = true;
        ListNode pre = null;
        ListNode temp = null;
        printList(head);
        while (fast.next != null && fast.next.next != null) {
            System.out.println("Fast: " + fast.val + " slow: " + slow.val + " temp: " + ((temp != null) ? (temp.val) : "Null") + " pre: " + ((pre != null) ? (pre.val) : "Null"));
            fast = fast.next.next;
            temp = slow.next;
            slow.next = pre;
            pre = slow;
            slow = temp;
            // fast=fast.next;
            // printList(head);
            // fast=fast.next;
            // System.out.println("Fast sfter change: "+fast.val);
        }
        System.out.println("Fast: " + fast.val + " slow: " + slow.val + " temp: " + ((temp != null) ? (temp.val) : "Null") + " pre: " + ((pre != null) ? (pre.val) : "Null"));

        if (fast.next != null) {
            fast = slow.next;
            slow.next = pre;
        } else {
            fast = slow.next;
            slow = pre;
        }
        System.out.println("From pre perspective");
        printList(pre);
        System.out.println("From slows perspective: ");
        printList(slow);
        System.out.println("from Fast perspective: ");
        printList(fast);
        while (slow != null && fast != null) {
            if (fast.val != slow.val) {
                return false;
            }
            System.out.println("slow: " + slow.val + " fast: " + fast.val);
            slow = slow.next;
            fast = fast.next;
            System.out.println(" after the shift slow: " + ((slow != null) ? (slow.val) : "Null") + " fast: " + ((fast != null) ? (fast.val) : "Null"));
        }
        return true;

    }

    public ListNode buildLinkedList(int[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }

        ListNode head = new ListNode(arr[0]);
        ListNode current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        System.out.println("Link List");
        ListNode dummy = head;
        while (dummy != null) {
            System.out.print(dummy.val + " --> ");
            dummy = dummy.next;
        }
        System.out.println();

        return head;
    }

    public void printList(ListNode head) {
        ListNode dummy = head;
        // System.out.println();
        while (dummy != null) {
            System.out.print(dummy.val + " --> ");
            dummy = dummy.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        LT_234 lt = new LT_234();
        int[] arr = {1, 2,5,4, 2, 1};
        ListNode head = lt.buildLinkedList(arr);
        System.out.println(lt.isPalindrome(head));

    }
}
