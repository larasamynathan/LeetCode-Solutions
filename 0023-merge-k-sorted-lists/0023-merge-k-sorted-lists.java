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
// class Solution {
//     public ListNode mergeKLists(ListNode[] list) {
    //     if(list==null || list.length==0)
    //     return null;
    //     ListNode result=list[0];
    //     for(int i=1;i<list.length;i++)
    //     {
    //         result=merge(result,list[i]);
    //     }
    //     return result;
    // }
    // private ListNode merge(ListNode l1,ListNode l2)
    // {
    //     ListNode dummy=new ListNode(0);
    //     ListNode curr=dummy;
    //     while(l1!=null && l2!=null)
    //     {
    //         if(l1!=null && l2!=null)
    //         {
    //             if(l1.val <=l2.val)
    //             {
    //                 curr.next=l1;
    //                 l1=l1.next;
    //             }

    //             else
    //             {
    //                 curr.next=l2;
    //                 l2=l2.next;
    //             }
    //             curr=curr.next;
    //         }
    //     }
    //         if(l1!=null)
    //         curr.next=l1;
    //         if(l2!=null)
    //         curr.next=l2;
            
    //         return dummy.next;
        
//     }
// }
/*class Solution {
    public ListNode mergeKLists(ListNode[] list) {
        PriorityQueue<ListNode > pq=new PriorityQueue<>((a,b)-> a.val-b.val);
        for(ListNode node:list)
        {
            if(node!=null)
            pq.offer(node);
        }
        ListNode dummy=new ListNode(0);
        ListNode curr=dummy;
        while(!pq.isEmpty())
        {
            ListNode node=pq.poll();
            curr.next=node;
            curr=curr.next;
            if(node.next !=null)
            {
                pq.offer(node.next);
            }
        }
        return dummy.next;
    }
    }*/
    
class Solution {

    public ListNode merge(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            }
            else {
                curr.next = l2;
                l2 = l2.next;
            }

            curr = curr.next;
        }

        if (l1 != null) {
            curr.next = l1;
        }

        if (l2 != null) {
            curr.next = l2;
        }

        return dummy.next;
    }

    private ListNode divide(ListNode[] lists, int left, int right) {

        if (left == right) {
            return lists[left];
        }

        int mid = left + (right - left) / 2;

        ListNode l1 = divide(lists, left, mid);
        ListNode l2 = divide(lists, mid + 1, right);

        return merge(l1, l2);
    }

    public ListNode mergeKLists(ListNode[] lists) {

        if (lists == null || lists.length == 0) {
            return null;
        }

        return divide(lists, 0, lists.length - 1);
    }
}
