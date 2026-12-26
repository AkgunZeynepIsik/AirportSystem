package airport;

public class BoardingRecord {
    private int passengerID;
    private String flightNumber;
    private long requestTime; //timestamp of the boarding and drop operation




    //Constructor
    public BoardingRecord(int passengerID, String flightNumber, long requestTime) {
        this.passengerID = passengerID;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
    //getter methods for accessing info
    public int getPassengerID() {
        return passengerID;
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public long getRequestTime() {
        return requestTime;
    }

    @Override  //override to use toString() method
    public String toString() {  //toString() method helps us to have clear output
        return "BoardingRecord[PassengerID=" + passengerID +
                ", Flight=" + flightNumber +
                ", RequestTime=" + requestTime + "]";
    }



}
