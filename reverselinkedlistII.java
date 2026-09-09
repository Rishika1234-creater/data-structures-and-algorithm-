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
    public ListNode reverseBetween(ListNode head, int left, int right) {
      ListNode curr = head;
      ListNode prevLeft = null;
      for(int i = 1 ; i<left ; i++){
          prevLeft = curr;
          curr = curr.next;
      }
      ListNode tail = curr;
      ListNode next = null;
      ListNode prev = null;
      for(int i = 0 ;i<right-left+1;i++){
        next = curr.next;
        curr.next = prev;
        prev = curr;
        curr=next;
      }
      if(prevLeft!=null){
        prevLeft.next = prev;
      }else{
        head = prev;
      }
      tail.next = curr;
      return head;
    }

}