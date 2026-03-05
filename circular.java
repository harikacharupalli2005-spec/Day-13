class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class cllmethod {
    Node head;

    void insertatend(int data) {
        Node newNode = new Node(data);

        // First node
        if (head == null) {
            head = newNode;
            newNode.next = head; // circular link
            return;
        }

        // Find last node
        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.next = head;
    }
    void insertAtBegin(int data){
        Node newnode=new Node(data);
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        newnode.next=head;
        temp.next=newnode;
        head=newnode;
    }
    void insertatpos(int pos,int data){
        if(pos==1){
            insertAtBegin(data);
            return;
        }
        Node newnode=new Node(data);
        Node temp=head;
        for(int i=1;i<pos-1;i++)
{
    temp=temp.next;
}
if(temp==head){
    System.out.println("Invalid position");
    return;
}
newnode.next=temp.next;
temp.next=newnode;
    }
    
void deleteatbegin(){
    if(head==null){
        return;
    }
    if(head.next==head){
        head=null;
        return;
    }
    Node last=head;
    while(last.next!=head){
        last=last.next;
    }
    head=head.next;
   last.next=head;
}
void deleteatend(){
    Node temp=head;
    //if there is only one node 
    if(head.next==head){
        head=null;
        return;
    }
    while(temp.next.next!=head){
temp=temp.next;
    }
    
    temp.next=head;
}
void deleteatmid(int pos){ //O(n)
        Node temp=head;
        for(int i=1;i<pos-1&&temp!=head;i++){
            temp=temp.next;
           
        }
        temp.next=temp.next.next;
  }
    void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println(temp.data);
    }
}

public class circular {
    public static void main(String args[]) {
        cllmethod cll = new cllmethod();
        cll.insertatend(10);
        cll.insertatend(20);
        cll.insertatend(30);
     cll.display();
     System.out.println("insert at begin");
        cll.insertAtBegin(6);
        cll.display();
        System.out.println("insert at position");
        cll.insertatpos(4,50);
        cll.display();
        System.out.println("delete at end");
        cll.deleteatend();
        cll.display();
        System.out.println("delete at pos");
        cll.deleteatmid(2);
        cll.display();
        System.out.println("delete at begin");
        cll.deleteatbegin();
        cll.display();
        cll.deleteatbegin();
        cll.display();
        
    }
}