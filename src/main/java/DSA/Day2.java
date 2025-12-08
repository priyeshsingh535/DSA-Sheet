package DSA;

class ListNode{
    int data;
    ListNode next;
    ListNode(int data)
    {
        this.data=data;
        this.next=null;
    }
}
public class Day2 {
    public static ListNode removeNthNode(ListNode head, int n)
    {
        ListNode fast=head;
        ListNode slow=head;
        for(int i=0;i<n;i++)
        {
            fast=fast.next;
        }
        if(fast==null)
            return head.next;
        while(fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }
        slow.next=slow.next.next;
        return head;
    }
    static void printList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
    public static void main(String[] args) {
        ListNode head=new ListNode(10);
        ListNode first=new ListNode(20);
        ListNode second=new ListNode(30);
        head.next=first;
        first.next=second;
        printList(head);
        removeNthNode(head, 2);
        printList(head);



    }
}
