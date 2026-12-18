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
    public ListNode deleteDuplicates(ListNode head) {
        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        ListNode temp=head;
        if(head==null){
            return head;
        }
        while(temp!=null){
            set.add(temp.val);
            temp=temp.next;
        }
        temp=head;
        ListNode prev= null;
        while(!set.isEmpty()){
            temp.val=set.removeFirst();
            prev=temp;
            temp=temp.next;

        }
        prev.next=null;
        
        
        return head;
        
    }
}