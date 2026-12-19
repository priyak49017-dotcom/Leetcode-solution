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
    public int size(ListNode head){
        int count=0;
        ListNode temp=head;
        while(temp != null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int pos=size(head)-n+1;
        ListNode temp=head;
        if(pos == 1){
            head=head.next;
            return head;
        }
        for(int i=1;i<pos-1;i++){
            temp=temp.next;
            

        }
        temp.next=temp.next.next;
        return head;
        
    }
}