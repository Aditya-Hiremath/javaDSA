package LinkedList;

public class CycleLinkedList {
    public ListNode detectCycle(ListNode head) {
        if(head==null || head.next==null){
            return null;
        }
        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next!=null){
            fast= fast.next.next;
            slow = slow.next;
            if(fast == slow){
                slow = head;
                while(slow!=fast){
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    public void removeCycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while(fast!=null && fast.next!=null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                slow = head;
                while(slow.next!=fast.next){
                    slow = slow.next;
                    fast=fast.next;
                }
                fast.next = null;
                break;
            }
        }
    }

    public boolean hasCycle(ListNode head) {
        if(head==null || head.next == null)return false;

        ListNode fast = head;
        ListNode slow = head;

        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(fast == slow)return true;
        }
        return false;
    }
    public static void main(String args []){

    }
}
