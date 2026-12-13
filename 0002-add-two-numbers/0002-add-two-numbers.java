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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        // l1 = reverseList(l1);
        // l2 = reverseList(l2);

        ListNode head = new ListNode(0);
        ListNode trav = head;
        int carry = 0;

        while(l1 != null && l2 != null){
            int sum = l1.val + l2.val + carry;
            ListNode temp = new ListNode(sum % 10);
            trav.next = temp;
            trav = temp;
            carry = sum / 10;
            l1 = l1.next;
            l2 = l2.next;
        }

        while(l1 != null){
            int sum = l1.val + carry;
            ListNode temp = new ListNode(sum % 10);
            trav.next = temp;
            trav = temp;
            carry = sum / 10;
            l1 = l1.next;
        }

        while(l2 != null){
            int sum = l2.val + carry;
            ListNode temp = new ListNode(sum % 10);
            trav.next = temp;
            trav = temp;
            carry = sum / 10;
            l2 = l2.next;
        }

        if(carry != 0){
            ListNode temp = new ListNode(carry);
            trav.next = temp;
        }

        return head.next;

    }
}