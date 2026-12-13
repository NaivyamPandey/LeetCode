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
    public ListNode partition(ListNode head, int x) {
        
        ListNode lessHead = new ListNode(0);
        ListNode lessTail = lessHead;

        ListNode moreHead = new ListNode(0);
        ListNode moreTail = moreHead;

        ListNode trav = head;

        while(trav != null){

            ListNode newNode = new ListNode(trav.val);

            if(trav.val < x){
                lessTail.next = newNode;
                lessTail = newNode;
            }
            else{
                moreTail.next = newNode;
                moreTail = newNode;
            }

            trav = trav.next;
        }

        lessHead = lessHead.next;
        moreHead = moreHead.next;

        if(lessHead == null && moreHead == null) return null;
        else if(lessHead == null){
            return moreHead;
        }

        lessTail.next = moreHead;

        return lessHead;
    }
}