
class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode newHead = null;
        ListNode temp = head;

        while (temp != null) {

            ListNode newNode = new ListNode(temp.val);

            newNode.next = newHead;
            newHead = newNode;

            temp = temp.next;
        }

        return newHead;
    }
}