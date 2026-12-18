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
    public ListNode middleNode(ListNode head) {
      ListNode slow=head;
      ListNode fast=head;

      while(fast!=null && fast.next!=null){
        slow=slow.next; // slow moves one point
        fast=fast.next.next;//fast moves two point when fast or fast.next == null we should return the slow 
      }
      return slow;
    }
}