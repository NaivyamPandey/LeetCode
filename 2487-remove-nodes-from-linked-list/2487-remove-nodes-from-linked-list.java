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
class Solution {

    public ListNode removeNodes(ListNode head) {
        
        Stack<ListNode> stack = new Stack<>();
        ListNode trav = head;
        ListNode dummy = new ListNode(0);
        while(trav != null){
            while(!stack.isEmpty() && stack.peek().val < trav.val){
                stack.pop();
            }
            stack.push(new ListNode(trav.val));
            trav = trav.next;
        }
        trav = dummy;
        while(!stack.isEmpty()){
            trav.next = stack.pop();
            trav = trav.next;
        }
        
        dummy = dummy.next;
        ListNode prev = null;
        ListNode curr = dummy;

        while(curr != null){
            dummy = curr;
            curr = curr.next;
            dummy.next = prev;
            prev = dummy;
        }
        return dummy;
    }   
}