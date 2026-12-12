package airport;

public class BoardingStack {
    private class Node {  //Inner Node class for linked list based stack.
        BoardingRecord data;
        Node next;

        Node(BoardingRecord data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top; //it points to top of stack (first in first out, FIFO).

    public BoardingStack() { //constructure
        this.top = null;
    }


    public void push(BoardingRecord record) { //Adds a new boarding record to the top of the stack
        Node newNode = new Node(record);//Create a newNode
        newNode.next = top;//Link the newNode to previous top of stack
        top = newNode;//Update top to the newNode
    }

    public BoardingRecord pop() {//Removes and returns the top boarding record from stack
        if (top == null) {
            System.out.println("Stack is empty! No boarding records to remove");
            return null;
        }
        BoardingRecord removed = top.data;
        top = top.next;//Move top to the next node down
        return removed;
    }

    public BoardingRecord peek() { //It only shows(returns) the boarding records without deleting
        if (top == null) {
            System.out.println("Stack is empty!! No boarding records to peek!!");
            return null;
        }
        return top.data;
    }


    public void printStack() { //It prints all boarding records from top to bottom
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





