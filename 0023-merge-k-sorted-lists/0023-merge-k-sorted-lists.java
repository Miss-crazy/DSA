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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->a.val - b.val);
//adding first node of each list into the priority queue
        for(ListNode node:lists){
            if(node!=null){
                pq.add(node);
            }
        }

        ListNode res = new ListNode(-1);
        ListNode ptr = res;

        while(!pq.isEmpty()){
            ListNode curr = pq.poll();

            ptr.next = curr;
            ptr = ptr.next;

            if(curr.next!=null){
                pq.add(curr.next);
            }
        }
        
        return res.next;
    }
}