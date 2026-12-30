public class sllinsertMid {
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
    public static void insertAtMid(Node head,int data)
    {
        Node newNode = new Node(data);
        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null)
        {
            slow = slow.next;
            fast = fast.next.next;
        }
        newNode.next=slow.next;
        slow.next=newNode;
        
    }
    public static void DisplayList(Node head)
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data);
            if(temp.next != null) System.out.print("->");
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        head.next.next.next=new Node(40);
        int data=25;
        insertAtMid(head,data);
        DisplayList(head);
    }
}
