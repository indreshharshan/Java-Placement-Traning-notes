
public class Queue {

    public static void main(String[] args) {
        queueList que = new queueList();
        que.push(10);
        que.push(20);
        que.push(30);
        que.push(40);
        que.push(50);
        que.print();
        que.dequeue();
        que.print();
        que.enqueue();
        que.print();
        System.out.println(que.peek());
        System.out.println("Size of the Queue : " + que.size);
        System.out.println("Queue is Empty : " + que.isEmpty());
    }
}

class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
        next = null;
    }
}

class queueList {

    Node head;
    int size;

    void dequeue() {
        head = head.next;
        size--;

    }

    void enqueue() {
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;

    }

    int peek() {
        return head.data;
    }

    void push(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newnode;
        }
        size++;
    }

    void print() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + "-->");
            temp = temp.next;

        }
        System.out.println("END");
    }

    boolean isEmpty() {
        return size == 0;
    }
}
