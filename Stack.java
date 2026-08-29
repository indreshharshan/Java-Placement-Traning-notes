public class Stack {
    public static void main(String args[]) {
        stackNode sn = new stackNode();

        sn.push(10);
        sn.push(20);
        sn.push(30);
        sn.push(40);
        sn.push(50);

        System.out.println("Popped: " + sn.pop());
        System.out.println("Peek: " + sn.peek());

        System.out.println("Stack:");
        sn.print();
    }
}

class node {
    int data;
    node next;

    node(int data) {
        this.data = data;
        this.next = null;
    }
}

class stackNode {
    node head;
    int size;

    void push(int data) {
        node newnode = new node(data);

        if (head == null) {
            head = newnode;
        } else {
            newnode.next = head;
            head = newnode;
        }
        size++;
    }

    int pop() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }

        int value = head.data;
        head = head.next;
        size--;
        return value;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Stack is Empty");
            return -1;
        }
        return head.data;
    }

    boolean isEmpty() {
        return size == 0;
    }

    void print() {
        node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }
}