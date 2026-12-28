package airport;


public class PassengerList {

    private static class Node {
        Passenger data;
        Node next;

        Node(Passenger data) { //Constructor
            this.data = data;
            this.next = null;
        }
    }

    private Node head; //They are our variables
    private Node tail;
    private int size;

    public PassengerList() {   // default constructor
        head = null;
        tail = null;
        size = 0;
    }

    public void addPassenger(Passenger p) { //It adds a new passenger in the passenger list
        Node newNode = new Node(p);
        if (head == null) { //if head is null
            head = newNode;
            tail = newNode;

        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;

    }


    public boolean removePassenger(int id) { //It removes id from the passenger list
        if (head == null) {
            return false;
        }
        if (head.data.getPassengerID() == id) {
            head = head.next;
            if (head == null) {
                tail = null;
            }

            size--;
            return true;
        }

        Node prev = head;
        while (prev.next != null && prev.next.data.getPassengerID() != id) {
            prev = prev.next;
        }

        if (prev.next == null) {
            return false; // it can not be found
        }
        if (prev.next == tail) {
            tail = prev;
        }
        prev.next = prev.next.next;
        size--;
        return true;
    }

    public Passenger findPassenger(int id) {  //Find method
        Node current = head; //Create a current node
        while (current != null) {
            if (current.data.getPassengerID() == id) {
                return current.data;
            }
            current = current.next;
        }
        return null;  //return

    }

    public int size() {
        return size;
    }

    public void printlist() { //Prints the current data
        if (head == null) {
            System.out.println("NO PASSENGERS");
            return;
        }
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }


    //Sorting method.First Class=1,Business Class=2,Economy Class=3
    private int classRank(String ticketClass) {
        if (ticketClass.equalsIgnoreCase("First")) {
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else {
            return 3;
        }

    }



    public void sortByTicketClass() { //merge sort
        if (head == null || head.next == null) {
            return;
        }

        head = mergeSort(head);


        tail = head;
        while (tail != null && tail.next != null) {
            tail = tail.next;
        }
    }

    private Node mergeSort(Node node) {
        if (node == null || node.next == null) {
            return node;
        }

        Node mid = getMiddle(node);
        Node rightHalf = mid.next;
        mid.next = null;

        Node left = mergeSort(node);
        Node right = mergeSort(rightHalf);

        return merge(left, right);
    }

    private Node getMiddle(Node node) {
        Node slow = node;
        Node fast = node.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    private Node merge(Node left, Node right) {
        if (left == null) return right;
        if (right == null) return left;

        Node mergedHead;
        // " <= " keeps the sort stable
        if (classRank(left.data.getticketClass()) <= classRank(right.data.getticketClass())) {
            mergedHead = left;
            left = left.next;
        } else {
            mergedHead = right;
            right = right.next;
        }

        Node current = mergedHead;
        while (left != null && right != null) {
            if (classRank(left.data.getticketClass()) <= classRank(right.data.getticketClass())) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }
            current = current.next;
        }

        if (left != null) {
            current.next = left;
        } else {
            current.next = right;
        }

        return mergedHead;
    }

    public Passenger[] toArray() {                          //This method copies the linked list into a temporary Passenger array,
        Passenger[] arr = new Passenger[size]; //Create an array            //enabling O(nlogn) Merge Sort without modifying the original list
        Node current = head;
        int index = 0;
        while (current != null) {
            arr[index++] = current.data;
            current = current.next;
        }
        return arr;
    }
}






