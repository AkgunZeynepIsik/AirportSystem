package airport;

public class BoardingStack {
    private class Node{  //Inner Node class for linked list based stack.
        BoardingRecord data;
        Node next;
        Node(BoardingRecord data){
            this.data = data;
            this.next = null;
        }
    }
}
