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
    public int numComponents(ListNode head, int[] nums) {
        HashSet<Integer> st = new HashSet<>();
        for(int n:nums){
            st.add(n);
        }
        int count=0;
        while(head!=null){
            if(st.contains(head.val)){
               if(head.next==null || !st.contains(head.next.val)){
                count++;
               } 
            }
            head=head.next;
        }
        return count;
        
    }
}