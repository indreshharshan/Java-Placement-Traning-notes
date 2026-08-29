class DoublyLinkedlist{
    public static void main(String[] args) {
       Linkedlist list=new Linkedlist();
       list.insertfront(10);


    

        node temp1=head,temp2=head;
        while(temp1!=null){
            System.out.print(temp1.data+ "--->");
            temp2=temp1;
            temp1=temp1.next;
        }
        System.out.println();
        while(temp2!=null){
            System.out.print(temp2.data+ "--->");
            temp2=temp2.prev;
        }
    }
}
class node{
    int data;
    node next;
    node prev;
    node(int data){
        this.data=data;
        next=null;
        prev=null;
    }
}
class linkList{
    node head=0, node=prev,int size=0;
    void insertfront(int data){
        node newnode=new node(data);
        if(head==null){
            head=newnode;
            size++;
        }
        else{
            newnode.next=head;
            head.prev=newnode;
            head=newnode;
            size++;
        }
        
    }
}
