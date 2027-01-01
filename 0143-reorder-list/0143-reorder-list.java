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
    public void reorderList(ListNode head) {
        //finding the middle partition
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        //reversing the second list 
        ListNode second=slow.next;
        ListNode prev = slow.next=null;
        while(second!=null){
          ListNode  tmp=second.next;
            second.next=prev;
            prev=second;
            second=tmp;
        }
        //reordering alternatively
        ListNode fir =head;
        ListNode sec=prev;
       
        while(sec!=null){
        ListNode tmp1=fir.next;
        ListNode tmp2=sec.next;
            fir.next=sec;
            sec.next=tmp1;
            fir=tmp1;
            sec=tmp2;
        }
    }
}