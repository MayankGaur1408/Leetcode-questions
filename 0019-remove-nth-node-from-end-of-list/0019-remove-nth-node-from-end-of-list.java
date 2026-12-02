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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null && n==0){
            return head;
        }
        ListNode curr=head;
        int len=0;
        while(curr!=null){
           len++;
           curr=curr.next;
        }
        if(len==n){
            return head.next;
        }
        curr=head;
        ListNode prev=null;
        for(int i=1;i<=(len-n);i++){
        prev=curr;
        curr=curr.next;
        }
        prev.next= curr.next;
        curr.next=null;
        return head;
    }
}