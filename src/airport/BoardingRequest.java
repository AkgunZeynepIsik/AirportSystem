package airport;

public class BoardingRequest {
    private int passengerID;
    private String flightNumber;
    private long requestTime;
     //constructor
    public BoardingRequest(int passengerID, String flightNumber, long requestTime) {
       this.passengerID=passengerID;
       this.flightNumber=flightNumber;
       this.requestTime=requestTime;
    }
    public int getPassengerID() {
        return passengerID;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

     public long getRequestTime() {
        return requestTime;
     }
      //we can use toString for printing a clear output
     @Override
    public String toString() {
        return "Passenger ID:"+passengerID+"\\Flight:"+flightNumber+"\\RequestTime:"+requestTime;
     }

}
