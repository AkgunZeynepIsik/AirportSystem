package airport;

public class Passenger {
    private int passengerID;
    private String passengerName;
    private String flightNumber;
    private String ticketClass; //First Class=1,Business Class=2,Economy Class=3
    private char boardingGroup;   // 'A' is for first class,'B' is business class and 'C' is for economy class

    public Passenger(int passengerID, String passengerName, String flightNumber,String ticketClass, char boardingGroup) {
        this.passengerID =passengerID;
        this.passengerName = passengerName;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;

    }

    //We need to define "the getter methods" because we can only access the variables (which defined private) via the getter methods.

    public int getPassengerID() {
        return passengerID;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getflightNumber() {
        return flightNumber;
    }
    public String getticketClass() {
        return ticketClass;
    }

    public char getboardingGroup() {
        return boardingGroup;
    }


    //We "toString" for printing the passenger details in a readable format.
    @Override
    public String toString() {
        return "Passenger ID:"+passengerID+"\n\n"+
        "Passenger Name:"+passengerName+"\n\n"+
        "Flight Number:"+flightNumber+"\n\n" +
        "Ticket Class(First,Business or Economy):"+ticketClass+"\n\n"+
        "Boarding Group(A,B or C):"+boardingGroup+"\n\n";








    }





}
