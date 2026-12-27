public class SizeofLL {
    public class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }

    }

    public static Node head;
    public static Node tail;

    public void addFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }

        newNode.next = head;

        head = newNode;

    }

    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = tail = newNode;
            return;
        }

        tail.next = newNode;
        tail = newNode;
    }

    public void printll() {
        if (head == null) {
            System.out.println("Linked List Is Empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Size of linked list
    public int sizeLL() {
        int count = 0;
        Node temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;

    }

    // Remove First in Linked List
    public int removeFirst() {
        if (head == null) {
            System.out.println("Linked list IS Empty");
            return Integer.MIN_VALUE;
        }
        int val = head.data;
        if (head == tail) {
            head = tail = null;
            return val;
        }
        head = head.next;
        return val;

    }

    // Remove Last in Linked List
    public int removeLast() {
        if (head == null) {
            System.out.println("Linked list IS Empty");
            return Integer.MIN_VALUE;
        }

        int val = tail.data;
        if (head == tail) {
            head = tail = null;
            return val;
        }

        Node temp = head;
        while (temp.next != tail) {
            temp = temp.next;
        }
        temp.next = null;
        tail = temp;
        return val;
    }

    public static void main(String[] args) {
        SizeofLL ll = new SizeofLL();
        ll.addFirst(10);
        ll.addLast(20);
        ll.addFirst(5);
        ll.printll();
        System.out.println("Size of Linked list :- " + ll.sizeLL());
        ll.removeLast();
        ll.printll();
    }
}
