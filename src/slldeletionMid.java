import java.util.*;
public class slldeletionMid {
    static class Node
    {
        int data;
        Node next;
        public Node(int data)
        {
            this.data=data;
            this.next=null;
        }
    }
    public static Node DeleteAtMid(Node head)
    {
        Node temp=head;
        Node slow=head;
        Node fast=head.next;
        while(fast!=null && fast.next!=null)
        {
            temp=slow;
            slow=slow.next;
            fast=fast.next.next;
        }
        temp.next=slow.next;
        return head;
    }
    public static void DisplayList(Node head)
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data);
            if(temp.next!=null) System.out.print("->");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Node head=null;
        Node tail=null;
        int n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            int data=sc.nextInt();
            Node newNode=new Node(data);
            if(head == null)
            {
                head=newNode;
                tail=newNode;
            }
            else
            {
                tail.next=newNode;
                tail=newNode;
            }
        }
        head=DeleteAtMid(head);
        DisplayList(head);
    }
}
