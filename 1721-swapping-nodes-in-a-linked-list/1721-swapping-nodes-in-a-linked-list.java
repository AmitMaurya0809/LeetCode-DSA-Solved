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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode ValOne;
        ListNode ValTwo;
        ListNode slow=head;
        ListNode fast=head;
        for(int i=1;i<k;i++){
            fast=fast.next;
        }
        ValOne=fast;
        fast=fast.next;
        while(fast!=null){
            slow=slow.next;
            fast=fast.next;
        }
        ValTwo=slow;
        int temp=ValOne.val;
        ValOne.val=ValTwo.val;
        ValTwo.val=temp;
        return head;
    }
}