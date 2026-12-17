package airport;

public class AirportSystemDemo {
    public static void main(String[] args) {
        AirportSystem system=new AirportSystem(); //Adding a system
        long baseTime=System.currentTimeMillis(); //currentTimeMillis() for

        System.out.println("<<<<< Adding 10 Passengers to Airport System >>>>"); //Adding 10 passengers
        system.addPassenger(new Passenger(41,"","AF11","First"));
        system.addPassenger(new Passenger(42,"Enes ","AF16","Business"));
        system.addPassenger(new Passenger(23,"Zeynep AKGUN","AF10","First"));
        system.addPassenger(new Passenger(46,"Isık OGUZ","AF51","First"));
        system.addPassenger(new Passenger(12,"Isık OGUZ","AF81","First"));
        system.addPassenger(new Passenger(16,"Isık OGUZ","AF41","First"));
        system.addPassenger(new Passenger(97,"Isık OGUZ","AF111","First"));
        system.addPassenger(new Passenger(85,"Isık OGUZ","AF113","First"));
        system.addPassenger(new Passenger(92,"Isık OGUZ","AF110","First"));
        system.addPassenger(new Passenger(10,"Isık OGUZ","AF151","First"));




        System.out.println("<<<<< Adding 5 Boarding Requests >>>>"); //Adding 5 boarding requests
        system.addBoardingRequest(new BoardingRequest(20,"AF11",baseTime+1000));
        system.addBoardingRequest(new BoardingRequest(30,"AF16",baseTime+2000));
        system.addBoardingRequest(new BoardingRequest(90,"AF111",baseTime+3000));
        system.addBoardingRequest(new BoardingRequest(210,"AF111",baseTime+4000));
        system.addBoardingRequest(new BoardingRequest(240,"AF10",baseTime+5000));

        System.out.println("<<<<< Adding 2 Initial Boarding Requests >>>>");  //Adding 2 initial boarding requests

    }
}
