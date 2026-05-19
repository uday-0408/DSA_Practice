public class LT_82 {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode current=null;
        ListNode temp=head;
        current=temp;
        while(temp!=null){
            if(temp.val==current.val){
                temp.next=(temp.next!=null)?temp.next.next:null;
            }else{
               temp=temp.next; 
            }
            current=temp;
        }
        return head;
    }
}
