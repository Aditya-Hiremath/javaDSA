package LinkedList;

public class middleOfLinkedList {
    public ListNode middleNode(ListNode head) {
        int count = 0;
        ListNode  cur = head;
        while(cur!=null){
            cur=cur.next;
            count++;
        }
        int i=1;
        cur=head;
        while(i<(count/2)+1){
            cur=cur.next;
            i++;
        }
        return cur;
    }
    public ListNode middleNodeWithSlowAndFast(ListNode head) {

        if(head.next==null)return head;
        ListNode fast = head;
        ListNode slow = head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow = slow.next;
        }
        return slow;
    }

}
