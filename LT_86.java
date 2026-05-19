
//  Definition for singly-linked list.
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

class LT_86 {

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode d = new ListNode(0); // dummy
        ListNode t = d;
        int c = 0; // carry

        while (true) {
            int a = 0;
            int b = 0;

            if (l1 != null) {
                a = l1.val;
            }

            if (l2 != null) {
                b = l2.val;
            }

            int s = a + b + c;
            if (s >= 10) {
                c = 1;
                s = s - 10;
            } else {
                c = 0;
            }

            ListNode nn = new ListNode(s);
            t.next = nn;
            t = nn;

            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }

            if (l1 == null && l2 == null && c == 0) {
                break;
            }
        }

        return d.next;
    }
}
