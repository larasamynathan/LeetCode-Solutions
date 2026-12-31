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
        ArrayList<Integer> num=new ArrayList<>();
        while(head!=null)
    {
        num.add(head.val);
        head=head.next;
    }
    int n=num.size();
    int ans[]=new int[n];
    Stack<Integer> st=new Stack<>();
    for(int i=n-1;i>=0;i--)
    {
        while(!st.isEmpty() && st.peek()<=num.get(i))
        st.pop();
        if(!st.isEmpty())
        
            ans[i]=st.peek();
        st.push(num.get(i));
    }
    return ans;
    }
}