import java.util.*;
public class sllDeletionEnd {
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
    public static Node DeleteAtEnd(Node head)
    {
        Node temp = head;
        Node slow = head;
        while(temp.next != null)
        {
            slow = temp;
            temp = temp.next;
        }
        slow.next = temp.next;
        return head;
    }
    public static void DisplayList(Node head)
    {
        Node temp=head;
        while(temp != null)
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
                head = newNode;
                tail = newNode;
            }
            else
            {
                tail.next = newNode;
                tail=newNode;
            }
        }
        head=DeleteAtEnd(head);
        DisplayList(head);
    }
}
