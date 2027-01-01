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
    public ListNode removeNodes(ListNode head) {
       Stack<ListNode > st=new Stack<>();
       ListNode curr=head;
       while(curr!=null)
       {
        while(!st.isEmpty()&& st.peek().val <curr.val)
        st.pop();
        st.push(curr);
        curr=curr.next;
       }
       ListNode dummy=new ListNode(0);
       ListNode tail=dummy;
       for(ListNode node:st)
       {
        tail.next=node;
        tail=tail.next;
       }
       tail.next=null;
       return dummy.next;
    }
}