package airport;

public class BoardingQueue {
    private class Node{ //It is inner class that include a linked-linked based queue(We create node)
        BoardingRequest data;
        Node next;
        Node(BoardingRequest data){ //constructor
            this.data = data;
            this.next=null;
        }
    }
    private Node front; //front:the first request in the queue.
    private Node rear;  //rear:the last request in the queue
    private int count; //Count keeps the number of requests in the queue.

    public void enqueue(BoardingRequest request){
        Node newNode=new Node(request);
        if(rear==null){
            front=newNode;
            rear=newNode;

        }else{
            rear.next=newNode;
            rear=newNode;
        }
       count++; //increase the count
    }

    public BoardingRequest dequeue(){//removing
        if(front==null){
            System.out.println("Queue is empty! No boarding requests to process.");
            return null;
        }
        BoardingRequest processed=front.data;
        front=front.next;

        if(front==null){
            rear=null;
        }

        count--;//decrease the count
        return processed;

    }
    public int size(){
        return count;
    }

    public void printQueue(){
        if(front==null){
            System.out.println("Boarding queue is empty.");
            return;
        }
        Node current=front;
        int position=1;
        while(current!=null){
            System.out.println(position+". "+current.data);
            current=current.next;
            position++;
        }

    }




}
