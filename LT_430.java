/*
// Definition for a Node.
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
};
*/
class Node {
    public int val;
    public Node prev;
    public Node next;
    public Node child;
}
class Solution_430{
    public Node flatten(Node head) {
        Node dummy = head;
        while(dummy!=null){
            if(dummy.child==null){
                dummy=dummy.next;
            }else{
                Node temp=dummy.next;
                Node last=last_child_node(dummy.child);
                dummy.next=dummy.child;
                dummy.child.prev = dummy;
                dummy.child=null;
                last.next=temp;
                if (temp != null) {
                    temp.prev = last;
                }
                
                dummy=dummy.next;
            }
        }
        return head;
    }
    public Node last_child_node(Node child){
        Node current = child;
        while(current.next!=null){
            if(current.child==null){
                current = current.next;
            }else{
                Node temp=current.next;
                Node last=last_child_node(current.child);
                current.next=current.child;
                current.child.prev=current;
                current.child=null;
                last.next=temp;
                if (temp != null) {
                    temp.prev = last;
                }
                current=last;
                
            }

        }
        return current;
    }
}