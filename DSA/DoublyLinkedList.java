public class DoublyLinkedList {

    // Node class representing each element in the list
    private class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    // Constructor
    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    // 1. Insert at beginning - Time Complexity: O(1)
    public void insertAtBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            // List is empty
            head = newNode;
            tail = newNode;
        } else {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        }
        System.out.println("Inserted " + data + " at beginning");
    }

    // 2. Insert at end - Time Complexity: O(1) (with tail reference)
    public void insertAtEnd(int data) {
        Node newNode = new Node(data);

        if (tail == null) {
            // List is empty
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
        System.out.println("Inserted " + data + " at end");
    }

    // 3.1 Display forward traversal - Time Complexity: O(n)
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("Forward traversal: ");
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // 3.2 Display backward traversal - Time Complexity: O(n)
    public void displayBackward() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        System.out.print("Backward traversal: ");
        Node current = tail;
        while (current != null) {
            System.out.print(current.data + " <-> ");
            current = current.prev;
        }
        System.out.println("NULL");
    }

    // 4.1 Delete first node - Time Complexity: O(1)
    public void deleteFirst() {
        if (head == null) {
            System.out.println("List is empty, cannot delete");
            return;
        }

        System.out.println("Deleting first node with value: " + head.data);

        if (head == tail) {
            // Only one node in the list
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
    }

    // 4.2 Delete last node - Time Complexity: O(1) (with tail reference)
    public void deleteLast() {
        if (tail == null) {
            System.out.println("List is empty, cannot delete");
            return;
        }

        System.out.println("Deleting last node with value: " + tail.data);

        if (head == tail) {
            // Only one node in the list
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
    }

    // 5. Delete a node by value - Time Complexity: O(n)
    public void deleteByValue(int value) {
        if (head == null) {
            System.out.println("List is empty, cannot delete");
            return;
        }

        Node current = head;

        // Search for the node with given value
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value " + value + " not found in the list");
            return;
        }

        System.out.println("Deleting node with value: " + value);

        // Adjust pointers based on position of node
        if (current == head) {
            deleteFirst();
        } else if (current == tail) {
            deleteLast();
        } else {
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
    }

    // 6. Delete node before a given value - Time Complexity: O(n)
    public void deleteBeforeValue(int value) {
        if (head == null || head.next == null) {
            System.out.println("Not enough nodes to delete before value " + value);
            return;
        }

        Node current = head.next; // Start from second node

        // Find the node with given value
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value " + value + " not found in the list");
            return;
        }

        Node nodeToDelete = current.prev;

        if (nodeToDelete == null) {
            System.out.println("No node exists before value " + value);
            return;
        }

        System.out.println("Deleting node before " + value + " (value: " + nodeToDelete.data + ")");

        // Adjust pointers
        if (nodeToDelete == head) {
            deleteFirst();
        } else {
            nodeToDelete.prev.next = current;
            current.prev = nodeToDelete.prev;
        }
    }

    // 7. Delete node after a given value - Time Complexity: O(n)
    public void deleteAfterValue(int value) {
        if (head == null || head.next == null) {
            System.out.println("Not enough nodes to delete after value " + value);
            return;
        }

        Node current = head;

        // Find the node with given value
        while (current != null && current.data != value) {
            current = current.next;
        }

        if (current == null) {
            System.out.println("Value " + value + " not found in the list");
            return;
        }

        Node nodeToDelete = current.next;

        if (nodeToDelete == null) {
            System.out.println("No node exists after value " + value);
            return;
        }

        System.out.println("Deleting node after " + value + " (value: " + nodeToDelete.data + ")");

        // Adjust pointers
        if (nodeToDelete == tail) {
            deleteLast();
        } else {
            current.next = nodeToDelete.next;
            nodeToDelete.next.prev = current;
        }
    }

    // 8. Find and display min and max values - Time Complexity: O(n)
    public void findMinMax() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        int min = head.data;
        int max = head.data;
        Node current = head.next;

        while (current != null) {
            if (current.data < min) {
                min = current.data;
            }
            if (current.data > max) {
                max = current.data;
            }
            current = current.next;
        }

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
    }

    // Utility method to get list size
    public int getSize() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Main method to test all operations
    public static void main(String[] args) {
        DoublyLinkedList dll = new DoublyLinkedList();

        System.out.println("=== Doubly Linked List Operations ===\n");

        // 1. Insert elements at the beginning: 10, 20
        System.out.println("1. Inserting at beginning:");
        dll.insertAtBeginning(10);
        dll.insertAtBeginning(20);
        dll.displayForward();
        System.out.println();

        // 2. Insert elements at the end: 30, 40, 5, 50
        System.out.println("2. Inserting at end:");
        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(5);
        dll.insertAtEnd(50);
        dll.displayForward();
        System.out.println();

        // 3. Display the list
        System.out.println("3. Displaying list:");
        dll.displayForward();
        dll.displayBackward();
        System.out.println();

        // 4. Delete operations
        System.out.println("4. Delete operations:");
        dll.deleteFirst();
        dll.displayForward();

        dll.deleteLast();
        dll.displayForward();
        System.out.println();

        // 5. Delete a node by value (20)
        System.out.println("5. Delete node with value 20:");
        dll.displayForward();
        dll.deleteByValue(20);
        dll.displayForward();
        System.out.println();

        // Reset list for remaining operations
        System.out.println("Resetting list for further operations...");
        dll = new DoublyLinkedList();
        dll.insertAtEnd(10);
        dll.insertAtEnd(20);
        dll.insertAtEnd(30);
        dll.insertAtEnd(40);
        dll.insertAtEnd(50);
        System.out.print("Current list: ");
        dll.displayForward();
        System.out.println();

        // 6. Delete node before value 30
        System.out.println("6. Delete node before value 30:");
        dll.deleteBeforeValue(30);
        dll.displayForward();
        System.out.println();

        // 7. Delete node after value 20
        System.out.println("7. Delete node after value 20:");
        dll.deleteAfterValue(20);
        dll.displayForward();
        System.out.println();

        // 8. Find min and max
        System.out.println("8. Finding minimum and maximum values:");
        dll.findMinMax();
        System.out.println();

        // Test edge cases
        System.out.println("=== Testing Edge Cases ===");
        DoublyLinkedList edgeCaseDLL = new DoublyLinkedList();

        System.out.println("\nA. Empty list operations:");
        edgeCaseDLL.displayForward();
        edgeCaseDLL.deleteFirst();
        edgeCaseDLL.deleteLast();
        edgeCaseDLL.deleteByValue(10);
        edgeCaseDLL.findMinMax();

        System.out.println("\nB. Single node list operations:");
        edgeCaseDLL.insertAtBeginning(100);
        edgeCaseDLL.displayForward();
        edgeCaseDLL.deleteBeforeValue(100);
        edgeCaseDLL.deleteAfterValue(100);
        edgeCaseDLL.findMinMax();

        System.out.println("\nC. Deleting non-existent value:");
        edgeCaseDLL.deleteByValue(999);

        System.out.println("\n=== Final Summary ===");
        System.out.println("Final list state:");
        dll.displayForward();
        System.out.println("List size: " + dll.getSize());
    }
}