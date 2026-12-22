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
    public int[] nextLargerNodes(ListNode head) {
        ListNode temp = head;
        int n=0;
        while(temp!=null){
            n++;
            temp=temp.next;
        }
        temp=head;
        int[] ans = new int[n];

        for(int i=0;i<n;i++){
            ListNode start = temp.next;
            int max = 0;
            while(start!=null){
                if(start.val > temp.val){
                    max = start.val;
                    break;
                }
                start = start.next;
            }
            ans[i]=max;
            temp= temp.next;
        }
        return ans;
    }
}