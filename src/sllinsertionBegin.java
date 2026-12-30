public class sllinsertionBegin {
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
    public static Node InsertAtBegin(Node head,int data)
    {
        Node newNode=new Node(data);
        newNode.next=head;
        return newNode;
    }
    public static void Displaylist(Node head)
    {
        Node temp=head;
        while(temp!=null)
        {
            System.out.print(temp.data);
            if(temp.next!=null)
            {
                System.out.print("->");
            }
            temp=temp.next;
        }
    }
    public static void main(String[] args) {
        Node head=new Node(10);
        head.next=new Node(20);
        head.next.next=new Node(30);
        int data=40;
        head=InsertAtBegin(head,data);
        Displaylist(head);
    }
    
}
