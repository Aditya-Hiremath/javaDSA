package LinkedList;

class Node{
    int val;
    Node next;
    Node(){}
    Node(int val){
        this.val=val;
    }
    Node(int val,Node next){
        this.val=val;
        this.next=next;
    }

}

public class SinglyLinkedList {
    Node head;

    public void addLast(int val){
        Node cur=head;
        Node newNode = new Node(val);
        if(head==null){
            head=newNode;
            return;
        }
        if(head.next==null){
            head.next=newNode;
            return;
        }
        while(cur.next!=null){
            cur=cur.next;
        }
        cur.next=newNode;
    }

    public void addFirst(int val){
        Node newNode = new Node(val);
        newNode.next=head;
        head=newNode;
    }

    public void deleteFirst(){
        if(head==null || head.next==null){
            head=null;
        }else{
            head=head.next;
        }

    }
    public void deleteLast(){
        if(head==null || head.next==null){
            head=null;
            return;
        }
        Node cur = head;
        while(cur.next.next!=null){
            cur=cur.next;
        }
        cur.next=null;
    }
    public void insertAt(int idx,int val){
        Node newNode = new Node(val);
        Node cur = head;
        while(idx>1){
            cur = cur.next;
            idx--;
        }
        newNode.next=cur.next;
        cur.next=newNode;
    }

    public void deleteAt(int idx){
        if(head==null || head.next==null){
            head=null;
            return;
        }
        Node cur = head;
        while(idx>1){
            cur = cur.next;
            idx--;
        }
        cur.next=cur.next.next;

    }

    public void printList(Node head){
        Node cur = head;
        while(cur!=null){
            System.out.println(cur.val);
            cur=cur.next;
        }
    }
    public static void main(String args []){
        SinglyLinkedList sl = new SinglyLinkedList();
        sl.addLast(1);
        sl.addLast(2);
        sl.addLast(3);
        sl.addLast(4);
        sl.addFirst(5);
        sl.insertAt(3,0);
        sl.deleteAt(3);

        sl.printList(sl.head);
    }
}
