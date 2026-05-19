
import java.util.HashMap;

// Definition for a Node.
class Node {

    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

public class LT_138 {

    public Node copyRandomList(Node head) {
        // Hashtable<Integer, Node> map = new Hashtable<>();
        HashMap<Node, Node> map2 = new HashMap<>();
        Node temp = head;
        Node t1 = new Node(0);
        Node dummy = t1;
        int position = 0;
        while (temp != null) {
            Node n = new Node(temp.val);// create a new node
            t1.next = n;
            t1 = n;// move to the new node
            map2.put(temp, temp.random);
            temp = temp.next;
        }
        temp = head;
        while (temp != null) {
            Node newNode = new Node(temp.val);
            t1.next = newNode;
            newNode.next = map2.get
        }
        // while (temp != null) {
        //     // Node n = new Node(temp.val);
        //     map.put(temp.val, temp);
        //     temp = temp.next;
        // }
        // temp = head;
        // while (temp != null) {
        //     Node n = map.get(temp.val);
        //     n.next = map.get(temp.next.val);
        //     n.random = (temp.random != null) ? map.get(temp.random.val) : null;
        //     temp = temp.next;
        //     t1.next = n;
        //     t1 = n;
        // }
        return dummy.next;
    }
}
