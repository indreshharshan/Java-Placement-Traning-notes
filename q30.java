class q30{
    public static void main(String[] args) {
        // create node 
        linkList list=new linkList();
        list.insertfront(10);
        list.insertfront(20);
        list.insertfront(30);
        list.insertfront(40);
        list.print();
        System.out.println();
        System.out.print(list.size);
        
        
    }
}

// class node creation
class node{
    int data;
    node next;
    node (int data){
        this.data=data;
        next=null;
    }
}
// Traversal node
class linkList{

    node head; int size=0;
    void insertfront(int data){
    node newnode=new node(data);
    if(head!=null){
       head=newnode;
       size++;
    }else{
        node temp=head;
        while(temp!=null){
            node pre=temp;
            temp=temp.next;
            if(temp==null){
                
            }
        }
    }
    }

    void print(){
        node temp=head;
        while(temp!=null){
         System.out.print(temp.data+ "-->");
         temp=temp.next;
         
        }
    }
}