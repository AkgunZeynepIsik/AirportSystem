package airport;

public class BoardingStack {
    private class Node {  //inner "Node" class for linked list based stack
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; //create top node

    public BoardingStack() { //constructor
        this.top = null;
    }


    public void push(BoardingRecord record) { //adds a new boarding record to the top of the stack
        Node newNode = new Node(record);
        newNode.next = top; //link the newNode to previous top of stack
        top = newNode; //update top to the newNode
    }

    public BoardingRecord pop() {//deletes and returns the top boarding record
        if (top == null) {
            System.out.println("Stack is empty! No boarding records to remove");
            return null;
        }
        BoardingRecord removed = top.data;
        top = top.next; //move top to the next node down
        return removed;
    }

    public BoardingRecord peek() { //this method returns the boarding records without deleting
        if (top == null) {
            System.out.println("Stack is empty!! No boarding records to peek!!");
            return null;
        }
        return top.data;
    }


    public void printStack() { //it prints all boarding records(top to bottom)
        if (top == null) {
            System.out.println("Boarding stack is empty!!");
            return;
        }
        Node current = top;
        int position = 1;
        while (current != null) {
            System.out.println(position + ". " + current.data);
            current = current.next;
            position++;

        }
    }

}





