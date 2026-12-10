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
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0 || head==null || head.next==null) return head;

        ListNode ptr = head , preptr = ptr , temp = head;
        int len = 0;
        while(ptr!=null){
            len+=1;
            preptr = ptr;
            ptr = ptr.next;
        }

        k = k%len ;
        int count = len-k , i=0;
        preptr.next = head;

        while(i<count){
            temp = head;
            head = head.next;
            i++;
        }
        temp.next = null;
        return head;
        
    }
}