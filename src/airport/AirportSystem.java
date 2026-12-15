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




}
