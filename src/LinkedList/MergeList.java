package LinkedList;

public class MergeList {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head = new ListNode(-1);
        ListNode cur = head;
        ListNode i = list1;
        ListNode j = list2;
        while(i!=null && j!=null){
            if(i.val<=j.val){
                cur.next=i;
                cur=cur.next;
                i=i.next;
            }else{
                cur.next=j;
                cur =cur.next;
                j=j.next;
            }
        }
        if(i==null){
            cur.next=j;
        }
        if(j==null){
            cur.next=i;
        }
        return head.next;

    }
}
