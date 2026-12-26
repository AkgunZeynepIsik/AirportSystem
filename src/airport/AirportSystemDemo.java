package airport;

public class AirportSystemDemo { //Creating the main airport system object
    public static void main(String[] args) { //Creating the main airport system object
        AirportSystem system = new AirportSystem(); //Getting the current system time in milliseconds to use as request timestamps
        long baseTime = System.currentTimeMillis();

        //Adding 10 passengers with different ticket classes
        System.out.println("<<<<< Adding 10 Passengers to Airport System >>>>>");
        system.addPassenger(new Passenger(41, "Lumiere Oguz", "AF11", "First", 'A'));
        system.addPassenger(new Passenger(42, "Enes Widay", "AF16", "Business", 'A'));
        system.addPassenger(new Passenger(23, "Zeynep Inci", "AF10", "Economy", 'B'));
        system.addPassenger(new Passenger(46, "Katie Fraser", "AF51", "First", 'B'));
        system.addPassenger(new Passenger(12, "Elise Boustany", "AF81", "Economy", 'C'));
        system.addPassenger(new Passenger(16, "Sam Heughan", "AF41", "Business", 'C'));
        system.addPassenger(new Passenger(97, "Isabelle Fies", "AF111", "Economy", 'C'));
        system.addPassenger(new Passenger(85, "Amelie Braz", "AF113", "First", 'A'));
        system.addPassenger(new Passenger(92, "Sibel Turk", "AF110", "Business", 'B'));
        system.addPassenger(new Passenger(10, "Maives Vania", "AF151", "Economy", 'B'));

        //Adding 5 boarding requests to the queue (with first in,first out way)
        System.out.println("\n<<<<< Adding 5 Boarding Requests >>>>>");
        system.addBoardingRequest(new BoardingRequest(41, "AF11", baseTime + 1000));
        system.addBoardingRequest(new BoardingRequest(42, "AF16", baseTime + 2000));
        system.addBoardingRequest(new BoardingRequest(23, "AF10", baseTime + 3000));
        system.addBoardingRequest(new BoardingRequest(46, "AF51", baseTime + 4000));
        system.addBoardingRequest(new BoardingRequest(12, "AF81", baseTime + 5000));

        //Adding 2 initial boarding records to the stack
        System.out.println("\n<<<<< Adding 2 Initial Boarding Records >>>>>");
        system.addBoardingRecord(new BoardingRecord(92, "AF110", baseTime));
        system.addBoardingRecord(new BoardingRecord(10, "AF151", baseTime + 500));

        //Processing 4 requests from the queue and moving them into the stack
        System.out.println("\n<<<<< Processing 4 Boarding Requests >>>>>");
        for (int i = 0; i < 4; i++) {
            system.processBoardingRequest();
        }

        //Printing the final state of linked List, queue, and stack
        system.printSystemState();

        //Sorting all registered passengers by ticketClass //First-> Business-> Economy
        system.sortAndPrintPassengersByTicketClass();
    }
}