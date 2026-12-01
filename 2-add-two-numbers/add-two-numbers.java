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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
    
           ListNode finalAns = new ListNode();
        ListNode ans = finalAns;

        int cnt1 = cnt(l1);
        int cnt2 = cnt(l2);

        int cnt = Math.max(cnt1, cnt2);
        int rem = 0;

        while (cnt > 0 || rem != 0) {

            int sum = rem;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            ans.val = sum % 10;
            rem = sum / 10;

            cnt--;

            if (cnt > 0 || rem != 0) {
                ans.next = new ListNode();
                ans = ans.next;
            }
        }

        return finalAns;
    }

    public int cnt(ListNode head)
    {   
        int cnt = 1;
        while(head.next != null)
        {
            head = head.next;
            cnt++;
        }
        return cnt;
    }
}