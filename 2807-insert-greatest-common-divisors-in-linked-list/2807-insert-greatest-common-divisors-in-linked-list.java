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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
         ListNode curr=head;
         while(curr.next!=null){
            int a=curr.val;
            int b=curr.next.val;
            int gcd= Gcd(a,b);

            ListNode newnode= new ListNode(gcd);
            newnode.next=curr.next;
            curr.next=newnode;
            curr=newnode.next;
         }
         return head;
    }
      public int Gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}