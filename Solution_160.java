
import java.util.HashSet;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution_160{
    public LT_25 getIntersectionNode(LT_25 headA, LT_25 headB) {
        HashSet<Integer> hs=new HashSet<>();
        LT_25 temp=headA;
        while(temp!=null){
            hs.add(System.identityHashCode(temp));
            temp=temp.next;
        }
        temp=headB;
        while(temp!=null){
            if(hs.contains(System.identityHashCode(temp))){
                return temp;
            }
            temp=temp.next;
        }
        return null;
    }
}