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
    public int getDecimalValue(ListNode head) {
       ListNode temp= reverse(head);
       int sum=0;
       int k=1;
       while(temp!=null){
        sum+=k*temp.val;
        k*=2;
        temp=temp.next;
       }
     return sum;    
    }
    public ListNode reverse(ListNode head){
        ListNode curr=head;
        ListNode f=null;
        ListNode b=null;
        while(curr!=null){
              f=curr.next;
              curr.next=b;
              b=curr;
              curr=f;
        }
        return b;
    }
}