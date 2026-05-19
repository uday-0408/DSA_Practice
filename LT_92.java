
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

public class LT_92 {

    public void testReverseBetween(int[] arr, int left, int right) {
        ListNode head = createLinkedList(arr);
        System.out.print("Original: ");
        printList(head);

        ListNode result = reverseBetween(head, left, right);
        System.out.print("Reversed: ");
        printList(result);
    }

    private ListNode createLinkedList(int[] arr) {
        if (arr.length == 0) {
            return null;
        }
        ListNode head = new ListNode(arr[0]);
        ListNode current = head;
        for (int i = 1; i < arr.length; i++) {
            current.next = new ListNode(arr[i]);
            current = current.next;
        }
        return head;
    }

    private void printList(ListNode head) {
        ListNode slow = head, fast = head;
        int count = 0;
        while (head != null && count < 100) {
            System.out.print(head.val + " ");
            head = head.next;
            count++;

            // Floyd's cycle detection
            if (fast != null && fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
                if (slow == fast) {
                    System.out.println("\nLoop detected! Breaking...");
                    return;
                }
            }
        }
        if (count >= 100) {
            System.out.println("\nToo many nodes, possible loop! Breaking...");
        } else {
            System.out.println();
        }
    }

    public ListNode reverseBetween1(ListNode head, int left, int right) {
        ListNode temp = head;
        ListNode prev = null;
        int idx = 1;
        do {
            prev = temp;
            temp = temp.next;
            idx++;
        } while (idx < left - 1);
        //now prev is at left-1 th node and temp is in n th node
        ListNode leftNode = temp;
        ListNode pre = temp;
        // pre.next=temp.next;
        temp = temp.next;
        idx++;
        ListNode next = null;
        while (idx < right) {
            // temp=temp.next;
            next = temp.next;
            temp.next = pre;
            pre = temp;
            temp = next;
            idx++;
        }
        System.out.println("hello");
        leftNode.next = next;
        temp.next = prev;

        return head;
    }

    public ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for (int i = 0; i < left - 1; i++) {
            prev = prev.next;
        }
        ListNode temp = prev.next;
        for (int i = 0; i < right - left; i++) {
            ListNode next = temp.next;
            temp.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        LT_92 solution = new LT_92();
        int[] arr = {1, 2, 3, 4, 5};
        solution.testReverseBetween(arr, 2, 4);
    }
}
