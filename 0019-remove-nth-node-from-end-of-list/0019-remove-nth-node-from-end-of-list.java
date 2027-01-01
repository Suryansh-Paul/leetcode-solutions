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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head ;
        ListNode slow =dummy;
        ListNode fast =dummy;
        //moving fast n hop advance than slow
        for(int i=0;i<n;i++){
            fast=fast.next;
        }
        //pointing slow in n-1 pos
        while(fast!=null && fast.next!=null){
            fast=fast.next;
            slow=slow.next;
        }
        //removing nth node
        slow.next=slow.next.next;
          return dummy.next;
    }
  
}