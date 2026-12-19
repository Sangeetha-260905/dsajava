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
    public ListNode reverseList(ListNode head) {
    
    // by using three pointers prev,curr,next 

    ListNode prev=null; // null 1-> 2->3->4->5->null
    ListNode curr=head;//1 is curr

    while(curr!=null){
       ListNode next=curr.next; //from 2 to next;
        curr.next=prev; //null<-1 2->3->4->5->null;
        prev=curr;//1 become prev ,next become curr and next become curr.next
        curr=next;
    }
    return prev;
    }
}