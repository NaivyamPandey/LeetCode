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
    public ListNode oddEvenList(ListNode head) {
        
        ListNode oddHead = new ListNode(0);
        ListNode oddTail = oddHead;

        ListNode evenHead = new ListNode(0);
        ListNode evenTail = evenHead;

        ListNode prev = null;
        ListNode trav = head;

        int cnt = 1;

        while(trav != null){
            prev = trav;
            trav = trav.next;

            if(cnt % 2 == 0){
                evenTail.next = prev;
                evenTail = prev;
                evenTail.next = null;
            }
            else{
                oddTail.next = prev;
                oddTail = prev;
                oddTail.next = null;
            }
            cnt++;
        }

        oddHead = oddHead.next;
        evenHead = evenHead.next;

        oddTail.next = evenHead;

        return oddHead;
    }
}