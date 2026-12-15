package airport;

public class AirportSystem {
    private PassengerList passengerList;
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;



    public AirportSystem(PassengerList passengerList, BoardingQueue boardingQueue) {
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }


    public void addPassenger(Passenger passenger) {//Adds a passenger to the linked list
        passengerList.addPassenger(passenger);
    }


    public void addBoardingRequest(BoardingRequest request) {
        boardingQueue.enqueue(request);
    }


    public void addBoardingRecord(BoardingRecord record) {
        boardingStack.push(record);
    }

    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();
        if (request != null) {
            BoardingRecord record =new BoardingRecord(
                    request.getPassengerId(),
                    request.getFlightNo(),
                    System.currentTimeMillis()

            );
            boardingStack.push(record);
            System.out.println("Processed Boarding Request --> Passenger ID: " + request.getPassengerId() + " (Flight Number: " + request.getFlightNo()+")");
        }
    }
    public void printSystemState(){
        System.out.println("\n----- CURRENT AIRPORT SYSTEM STATE ------");
        System.out.println("\n-1- Registered Passengers: ");  //Linked List
        passengerList.printlist();
        System.out.println("\n-2- Waiting Boarding Requests (Size: "+boardingQueue.size()+"):");//Queue
        boardingQueue.printQueue();
        System.out.println("\n-3- Completed Boarding Records"); //Stack
        boardingStack.printStack();

    }

    public void sortAndPrintPassengersByTicketClass(){
        Passenger[] passengers=passengerList.toArray();
        if(passengers.length>1){
            mergeSort(passengers,0,passengers.length-1);
        }
        System.out.println("\n ----- PASSENGERS SORTED BY TICKET CLASS ------");
        for(int i=0;i<passengers.length;i++){
            System.out.println((i+1)+". "+passengers[i]);
        }
    }

    private int getClassPriority(String ticketClass){
        if(ticketClass.equals("First")) return 1;
        if(ticketClass.equals("Business")) return 2;
        return 3;//It means the ticket class is ECONOMY
    }







}
