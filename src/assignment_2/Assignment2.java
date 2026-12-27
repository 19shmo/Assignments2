package assignment_2;

public class Assignment2 {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Add element to the end of the list
    static Node add(Node head, int data) {
        Node newNode = new Node(data);

        if (head == null) {
            return newNode;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        return head;
    }

    // Display the linked list
    static void display(Node head) {
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }

        System.out.println("null");
    }

    // Q5: Concatenate two linked lists
    static Node concatenate(Node first, Node second) {
        if (first == null) {
            return second;
        }

        Node current = first;

        while (current.next != null) {
            current = current.next;
        }

        current.next = second;
        return first;
    }

    // Q6: Rotate linked list to the right by k places
    static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null || k <= 0) {
            return head;
        }

        int length = 1;
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
            length++;
        }

        k = k % length;

        if (k == 0) {
            return head;
        }

        tail.next = head;

        int steps = length - k;
        Node newTail = tail;

        while (steps > 0) {
            newTail = newTail.next;
            steps--;
        }

        Node newHead = newTail.next;
        newTail.next = null;

        return newHead;
    }

    // Q7: Search for an element and return its position
    static int search(Node head, int value) {
        Node current = head;
        int position = 0;

        while (current != null) {
            if (current.data == value) {
                return position;
            }

            current = current.next;
            position++;
        }

        return -1;
    }

    // Q8: Find the index of a given value
    static int findIndex(Node head, int value) {
        return search(head, value);
    }

    // Q9: Remove an element at a specific position
    static Node removeAt(Node head, int position) {
        if (head == null || position < 0) {
            return head;
        }

        if (position == 0) {
            return head.next;
        }

        Node current = head;

        for (int i = 0; i < position - 1; i++) {
            if (current.next == null) {
                return head;
            }
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }

        return head;
    }

    public static void main(String[] args) {

        Node list1 = null;
        list1 = add(list1, 10);
        list1 = add(list1, 20);
        list1 = add(list1, 30);

        Node list2 = null;
        list2 = add(list2, 40);
        list2 = add(list2, 50);

        System.out.println("Original List 1:");
        display(list1);

        System.out.println("Original List 2:");
        display(list2);

        // Q5
        Node merged = concatenate(list1, list2);
        System.out.println("Q5 - Concatenated List:");
        display(merged);

        // Q6
        merged = rotateRight(merged, 2);
        System.out.println("Q6 - Rotated List:");
        display(merged);

        // Q7
        System.out.println("Q7 - Position of 30: "
                + search(merged, 30));

        // Q8
        System.out.println("Q8 - Index of 50: "
                + findIndex(merged, 50));

        // Q9
        merged = removeAt(merged, 2);
        System.out.println("Q9 - After Removing Position 2:");
        display(merged);
    }
}
