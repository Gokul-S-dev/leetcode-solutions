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
        if(head==null || head.next==null || k==0){
            return head;
        }
        int n=0;
        ListNode temp = head;
        while(temp!=null){
            n++;
            temp=temp.next;
        }
        k = k % n;
        // temp=head;
        for(int i=0;i<k;i++){
            ListNode start = head;
            ListNode prev = null;
            while(start.next!=null){
                prev = start;
                start=start.next;
            }
            prev.next=null;
            start.next=head;
            head=start;
            // temp=temp.next;
        }
        return head;
    }
}