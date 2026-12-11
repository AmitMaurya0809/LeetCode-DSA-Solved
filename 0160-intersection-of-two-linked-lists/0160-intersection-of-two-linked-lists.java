/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    int lengthLL(ListNode head){
        int len=0;
        ListNode temp=head;
        while(temp!=null){
            temp=temp.next;
            len++;
        }
        return len;
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int len1=lengthLL(headA);
        int len2=lengthLL(headB);
        if(len1>len2){
            int n=len1-len2;
            for(int i=1;i<=n;i++){
                headA=headA.next;
            }
        }else if(len1<len2){
            int n=len2-len1;
            for(int i=1;i<=n;i++){
                headB=headB.next;
            }
        }
        while(headA!=null && headB!=null){
            if(headA==headB){
                return headA;
            }
            headA=headA.next;
            headB=headB.next;
        }
        return null;
    }
}