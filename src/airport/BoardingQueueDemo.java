package airport;

public class BoardingQueueDemo {
    public static void main(String[] args){ //demo class

        BoardingQueue queue=new BoardingQueue();//create a new queue
        long baseTime=System.currentTimeMillis(); //It returns the current time in milliseconds since January 1, 1970 (UTC)

        System.out.println("<<<<<<< Adding 8 Boarding Requests >>>>>>>");
        queue.enqueue(new BoardingRequest(7,"AF11",baseTime+1000));
        queue.enqueue(new BoardingRequest(8,"AF16",baseTime+2000));
        queue.enqueue(new BoardingRequest(9,"AF11",baseTime+3000));
        queue.enqueue(new BoardingRequest(10,"AF10",baseTime+4000));
        queue.enqueue(new BoardingRequest(11,"AF13",baseTime+5000));
        queue.enqueue(new BoardingRequest(12,"AF11",baseTime+6000));
        queue.enqueue(new BoardingRequest(13,"AF13",baseTime+7000));
        queue.enqueue(new BoardingRequest(14,"AF11",baseTime+8000));


        System.out.println("Total requests in queue: "+queue.size()); //show the queue size


        System.out.println("\n--- Processing 3 Boarding Requests ---");

        for(int i=0;i<3;i++){ //for loop block to print the  processed easier
            BoardingRequest processed=queue.dequeue();
            System.out.println("Processed:"+processed);

        }

        System.out.println("\n--- Remaining Boarding Queue(Size:"+queue.size()+") ---");
        queue.printQueue();//show the final result



    }

}
