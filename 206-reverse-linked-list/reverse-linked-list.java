class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;

        while (temp != null)
        {
            ListNode front = temp.next;   // save the next node before breaking the link
            temp.next = prev;             // reverse the link
            prev = temp;                  // move prev forward
            temp = front;                 // move temp forward
        }
        return prev;                      // new head
    }
}