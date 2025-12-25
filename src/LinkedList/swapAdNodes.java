package LinkedList;

public class swapAdNodes {
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null)return head;
        ListNode prev = null;
        ListNode i = head;
        ListNode j = head.next;
        ListNode k = null;

        while(i!=null && j!=null){
            k = j.next;
            j.next = i;
            i.next = k;
            if(prev!=null){
                prev.next = j;
            }else{
                head = j;
            }
            prev = i;
            i = k;
            if(k!=null){
                j=k.next;
            }else{
                j=null;
            }
        }
        return head;
    }
}
