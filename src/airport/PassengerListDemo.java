package airport;

public class PassengerListDemo {   //it is our demo class
    public static void main(String[] args){
       System.out.println("==TASK 1:PASSENGER LIST DEMO==");
       System.out.println();

       PassengerList list=new PassengerList();
        //I want to add 6 passengers to my airplane system
        list.addPassenger(new Passenger(1,"Claire Beauchamp","AF16","First",'A'));

        list.addPassenger(new Passenger(2,"Jamie Malcolm","AF16","First",'A'));

        list.addPassenger(new Passenger(3,"Sophie Baek","AF11","Economy",'C'));

        list.addPassenger(new Passenger(4,"Ellen Mackenzie","AF16","Business",'B'));

        list.addPassenger(new Passenger(5,"Brian Fraser ","AF16","Business",'B'));

        list.addPassenger(new Passenger(6,"Benedict Bridgerton","AF11","Economy",'C'));



        System.out.println("-----INITIAL PASSENGER LIST-----");
        list.printlist();
        System.out.println();


        //remove a passenger by ID
        System.out.println("--REMOVING PASSENGER WITH ID 4--");
        if(list.removePassenger(4)){
            System.out.println("Passenger 4 removed.");

        }else{
            System.out.println("Passenger 4 not found.");
        }System.out.println();


       //Search a passenger by ID.
        System.out.println("--SEARCHING FOR PASSENGER WITH ID 2--");
        Passenger found=list.findPassenger(2);
        if(found!=null){
            System.out.println("Found: "+ found);
        }else{
            System.out.println("Passenger"+ found +"not found.");
        }
        System.out.println();

        //Print the final list.
        System.out.println("--FINAL PASSENGER LIST--");
        list.printlist();











    }
}
