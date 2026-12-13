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
    public ListNode reverse(ListNode head){
        ListNode prev =null;
        ListNode curr=head;
        while(curr!=null){
            ListNode nxt=curr.next;
            curr.next=prev;
            prev = curr;
            curr=nxt;
        }
        return prev;
    }
    public int pairSum(ListNode head) {

        ListNode slow =head;
        ListNode fast =head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode head1=reverse(slow);


        int maxVal = Integer.MIN_VALUE;
        while(head.next!=null){
            int maxi = head.val+head1.val;
            maxVal=Math.max(maxi,maxVal);
            head=head.next;
             head1=head1.next;

        }
        return maxVal;
        
    }
}