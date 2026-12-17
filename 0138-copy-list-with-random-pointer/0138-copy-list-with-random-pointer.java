/*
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
*/

class Solution {
    public Node copyRandomList(Node head) {

        HashMap<Node, Node> map = new HashMap<>();
        Node trav = head;
        while(trav != null){
            map.put(trav, new Node(trav.val));
            trav = trav.next;
        }
        trav = head;
        while(trav != null){
            map.get(trav).next = map.get(trav.next);
            map.get(trav).random = map.get(trav.random);
            trav = trav.next;
        }
        trav = head;
        return map.get(trav);
    }
}