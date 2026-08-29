class SinglyLinkedlist {

    public static void main(String[] args) {

        linkList list = new linkList();
        list.insertfront(10);  
        list.insertfront(20);
        list.insertfront(30);
        list.insertfront(40);
        list.print();
        System.out.println();
        list.reverse();

    }
}

// class node creation
class node {

    int data;
    node next;

    node(int data) {
        this.data = data;
    }
}
// Traversal node 

class linkList {

    node head;
    int size = 0;

    void insertfront(int data) {
        node newnode = new node(data);
        if (head == null) {
            head = newnode;
            size++;
        } else {
            newnode.next = head;
            head = newnode;
            size++;
        }
    }

    void print() {
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;

        }
    }

    void append(int data) {
        node newnode = new node(data);
        if (head == null) {
            head = newnode;
            size++;
        } else {
            node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
            size++;
        }
    }
    

    void insert(int data, int index) {
        node newnode = new node(data);

        if (index == 0) {
            insertfront(data);
        }
        else if (index == size - 1) {
            append(data);
        } 
        else if (index >= 1 && index < size - 1) {
            node temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }
            newnode.next = temp.next;
            temp.next = newnode;
            size++;
        } 
        else {
            System.out.println("Index out of bound");
        }
    }
    void deletefront(){
        head=head.next;
        size--;
    }
    void deletelast(int index){
        if(index==0){
            deletefront();
        }else if(index==size-1){
            deletelast(index);
        }else if(index>=0&&index<size-1){
            node temp=head;
            for(int i=0;i<index-1;i++){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            size--;
        }else{
            System.out.println("IndexOutOfBound");
        }
    }
    int max(){
        node temp=head;
        int max=temp.data;
        while(temp!=null){
            if(temp.data>max){
                max=temp.data;
            }
            temp=temp.next;
        }
        return max;
    }
     int get(int index){
        node temp=head;
        for(int i=0;i<index;i++){
            temp=temp.next;
        }
        return temp.data;
    }
    boolean search(int data){
        node temp=head;
        while(temp!=null){
            if(temp.data==data){
                return true;
            }
            temp=temp.next;
        }
        return false;
    }
    void reverse(){
        node temp=head;
        int k=1;
        while(temp!=null){
            node temp2=head;
            for(int i=0;i<size-k;i++){
                temp2=temp2.next;
            }
            k++;
            System.out.print(temp2.data+ "-->");
            temp=temp.next;

        }

    }
}
