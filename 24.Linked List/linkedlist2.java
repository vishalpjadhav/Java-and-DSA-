public class linkedlist2 {
    public static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    public void addFirst(int data) {
        // Step 1 - Create new Node
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }
        // Step 2 - newNode next = head
        newNode.next = head;

        // Step 3 - Update Head
        head = newNode;
    }

    public void addLast(int data) {
        // Step 1 - Create new Node
        Node newNode = new Node(data);
        size++;
        if (head == null) {
            head = tail = newNode;
            return;
        }

        // Step 2 - tail next = newNode
        tail.next = newNode;

        // Step 3 - Update tail
        tail = newNode;
    }

    public void printll() {
        if (head == null) {
            System.out.println("Linked list is empty");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // add in the middle of linked list
    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
    }

    public static void main(String[] args) {
        linkedlist2 ll = new linkedlist2();
        ll.addFirst(1);
        ll.printll();
        ll.addLast(2);
        ll.printll();
        ll.addLast(10);

        ll.printll();
        ll.add(2, 44);
        ll.printll();
        System.out.println("The size of Linked list is = "+ size);
    }
}
