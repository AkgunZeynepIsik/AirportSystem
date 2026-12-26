package airport;

public class BoardingRequest {
    private int passengerId;
    private String flightNo;
    private long requestTime; //Request timestamp in milliseconds.

    public BoardingRequest(int passengerId, String flightNo, long requestTime) {  //Adding the constructor
        this.passengerId = passengerId;
        this.flightNo = flightNo;
        this.requestTime = requestTime;
    }
    public int getPassengerId() { //the getter method for passenger ID!!
        return passengerId;
    }
    public String getFlightNo() { //getter method for flight number
        return flightNo;
    }

    public long getRequestTime() {//getter method for request time
        return requestTime;
    }

    @Override //overriding
    public String toString() {  //I use toString to print the outputs clearly
        return "Boarding Request[PassengerID="+passengerId+
                ", Flight Number="+flightNo+
                ", Request Time="+requestTime+"]";
    }

}
