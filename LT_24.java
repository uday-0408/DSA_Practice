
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

public class LT_24 {

    public ListNode swapPairs(ListNode head) {
        if(head==null){
            return null;
        }
        ListNode temp = head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        while (temp.next != null) {
            ListNode temp2 = temp.next;
            temp.next = temp2.next;
            temp2.next = temp;
            temp=temp.next;
        }
        return dummy.next;
    }
}
