package Streams;

import java.util.Stack;
import java.util.stream.IntStream;
class ListNode{
    int data;
    ListNode next;
    ListNode(int data)
    {
        this.data=data;
        this.next=null;
    }
}


public class ParallelStream {
    public static ListNode reverseList(ListNode head)
    {
        ListNode prev=null;
        ListNode curr=head;

        while(curr!=null)
        {
            //step1(Store the address of next node
            ListNode nextNode=curr.next;
            //break the link
            curr.next=prev;
            //sttep 3
            prev=curr;
            curr=nextNode;

        }
        return prev;

//        ListNode temp=head;
//        Stack<Integer>st=new Stack<>();
//        while(temp!=null)
//        {
//            st.push(temp.data);
//            temp=temp.next;
//        }
//        temp=head;
//        while(!st.isEmpty()) {
//            temp.data = st.pop();
//            temp = temp.next;
//        }
    }
    public static ListNode findMiddleNode(ListNode head)
    {
        if(head==null)
            return null;
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;

//        int size=0;
//        ListNode temp=head;
//        while(temp!=null)
//        {
//            size++;
//            temp=temp.next;
//        }
//        size=size/2;
//        temp=head;
//        for(int i=0;i<=size;i++)
//        {
//            temp=temp.next;
//        }
//        return temp;
    }

   public static void printList(ListNode head)
   {
       ListNode temp=head;
       if(temp!=null)
       {
           System.out.print(temp.data);
           temp=temp.next;
       }
       while(temp!=null)
       {
           System.out.print("->"+temp.data);
           temp=temp.next;
       }
   }

    public static void main(String[] args) {
        ListNode head=new ListNode(1);
        ListNode node1=new ListNode(2);
        ListNode node2=new ListNode(3);
        ListNode node3=new ListNode(4);

        head.next=node1;
        node1.next=node2;
        node2.next=node3;
        node3.next=null;
//        printList(head);
//        System.out.println();
//        ListNode ans=findMiddleNode(head);
//        System.out.println(ans.data);

        head=reverseList(head);
        printList(head);

        //1->2->3->4
//        System.out.println("Hi");
//        long start=0;
//        long end=0;
//        start=System.currentTimeMillis();
//        IntStream.range(1,100).forEach(System.out::println);
//        end=System.currentTimeMillis();
//
//        System.out.println("time took in sequencial stream is "+(end-start));
//
//        start=System.currentTimeMillis();
//        IntStream.range(1,100).parallel().forEach(System.out::println);
//        end=System.currentTimeMillis();
//        System.out.println("Time too by parallel stream is "+(end-start));
    }
}
