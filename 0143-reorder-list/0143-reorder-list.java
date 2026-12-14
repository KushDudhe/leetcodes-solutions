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
    public void reorderList(ListNode head) {
        Stack<ListNode> s = new Stack<>();
        ListNode temp = head;
        int n=0;
        while(temp!=null) {
            s.push(temp);
            temp = temp.next;
            n++;
        }
        ListNode curr = head;
        for(int i=0;i<n/2;i++) {
            ListNode first = curr.next;
            ListNode last = s.pop();
            curr.next = last;
            last.next = first;
            curr = first;
        }
        curr.next = null;
    }
}