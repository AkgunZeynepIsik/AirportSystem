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





}
