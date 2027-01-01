public class SizeofLL {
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

    // Add middle of linked list
    public void add(int idx, int data) {
        if (idx == 0) {
            addFirst(data);
            return;
        }
        Node newNode = new Node(data);
        Node temp = head;
        int i = 0;
        while (i < idx - 1) {
            temp = temp.next;
            i++;
        }

        newNode.next = temp.next;
        temp.next = newNode;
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

    // Search(Iterative)
    public int searchLL(int key) {
        Node temp = head;
        int idx = 0;
        while (temp != null) {
            if (temp.data == key) {
                return idx;
            }
            idx++;
            temp = temp.next;

        }
        return -1;
    }

    // Search(Recursive)
    public int helper(Node head, int key) {
        if (head == null) {
            return -1;
        }
        if (head.data == key) {
            return 0;
        }

        int idx = helper(head.next, key);
        if (idx == -1) {
            return -1;
        }
        return idx + 1;
    }

    public int recSearch(int key) {
        return helper(head, key);
    }

    // Reverse a linked list
    public void reverseLL() {
        Node prev = null;
        Node curr = tail = head;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    // find and remove nth node from last
    public void deleteNthFromEnd(int n) {
        int sz = 0;
        Node temp = head;
        while (temp != null) {
            temp = temp.next;
            sz++;
        }

        if (n == sz) {
            head = head.next;
            return;
        }

        int i = 1;
        int iToFind = sz - n;
        Node prev = head;
        while (i < iToFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
        return;
    }

    // Check if linked list is palindrome or not

    public Node findMidNode(Node head) {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean checkPalindrome() {
        if (head == null || head.next == null) {
            return true;
        }

        Node mid = findMidNode(head);

        Node curr = mid;
        Node prev = null;
        Node next;

        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;
        Node left = head;
        while (right != null) {
            if (left.data != right.data) {
                return false;

            }
            right = right.next;
            left = left.next;

        }
        return true;
    }

    // Detecting Cycle in Linked List
    public boolean isCycle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    // Remove Cycle From linked List
    public static void removeCycle() {
        Node slow = head;
        Node fast = head;
        boolean cycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                cycle = true;
                break;
            }
        }

        if (cycle == false) {
            return;
        }
        // Find starting point of cycle
        slow = head;
        Node prev = null;
        while (slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }
        // Handle cycle starting at head
        if (prev == null) {
            prev = fast;

            while (prev.next != slow) {
                prev = prev.next;
            }
        }
        // Remove Cycle
        prev.next = null;
        tail = prev;
    }

    public static void main(String[] args) {
        SizeofLL ll = new SizeofLL();
        // ll.addFirst(1);
        // ll.addFirst(2);
        // ll.addLast(1);
        // ll.addLast(2);

        head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        Node temp = new Node(4);
        head.next.next.next = temp;
        temp.next = head.next.next;
        // ll.printll();
        System.out.println(ll.isCycle());
        removeCycle();
        ll.printll();
        System.out.println(ll.isCycle());

        // ll.add(2, 3);
        // ll.printll();
        // ll.removeLast();
        // ll.printll();
        // System.out.println("Size of Linked list :- " + ll.sizeLL());
        // System.out.println("Key found at index (Iterative) :- " + ll.searchLL(5));
        // System.out.println("key found at index (Iterative) :- " + ll.searchLL(10));
        // System.out.println("key found at index (Recursive) :- " + ll.recSearch(3));
        // System.out.println("key found at index (Recursive) :- " + ll.recSearch(10));
        // ll.reverseLL();
        // ll.deleteNthFromEnd(3);
        // ll.printll();
        // System.out.println(ll.checkPalindrome());
    }
}
