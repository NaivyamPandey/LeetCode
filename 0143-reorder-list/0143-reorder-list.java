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

    public ListNode reverseList(ListNode head){
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){
            head = curr;
            curr = curr.next;
            head.next = prev;
            prev = head;
        }

        return head;
    }

    public void reorderList(ListNode head) {

        if(head == null || head.next == null) return;
        
        ListNode trav = null;
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            trav = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        trav.next = null;

        ListNode trav1 = head;
        ListNode trav2 = reverseList(slow);
        ListNode curr = trav1;

        while(trav1 != null){
            curr = trav1;
            trav1 = trav1.next;
            curr.next = trav2;
            curr = trav2;
            trav2 = trav2.next;
            if(trav1 != null){
                curr.next = trav1;
            }
        }
    }
}