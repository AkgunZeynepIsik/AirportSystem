package airport;

public class AirportSystem {
    private PassengerList passengerList;       // Creating linked list(passenger list),queue (boarding queue) and a stack (boarding stack)
    private BoardingQueue boardingQueue;
    private BoardingStack boardingStack;



    public AirportSystem() {   //Constructor
        this.passengerList = new PassengerList();
        this.boardingQueue = new BoardingQueue();
        this.boardingStack = new BoardingStack();
    }


    public void addPassenger(Passenger passenger) {//Adds a passenger to the linked list
        passengerList.addPassenger(passenger);
    }


    public void addBoardingRequest(BoardingRequest request) { //Adding method for requests (queue)
        boardingQueue.enqueue(request);
    } //inserting a request in the queue


    public void addBoardingRecord(BoardingRecord record) { //Add method for records(stack)
        boardingStack.push(record);
    } //inserting a request in the stack

    public void processBoardingRequest() {
        BoardingRequest request = boardingQueue.dequeue();//Removing a request from the queue
        if (request != null) { //if the request is not null
            BoardingRecord record =new BoardingRecord(
                    request.getPassengerId(),
                    request.getFlightNo(),
                    System.currentTimeMillis()

            );
            boardingStack.push(record);//inserting records into the stack
            System.out.println("Processed Boarding Request --> Passenger ID: " + request.getPassengerId() + " (Flight Number: " + request.getFlightNo()+")");
        }
    }
    public void printSystemState(){ //printSystemState() prints the all data what we need
        System.out.println("\n----- CURRENT AIRPORT SYSTEM STATE ------");
        System.out.println("\n-1- Registered Passengers: ");  //Linked List
        passengerList.printlist();
        System.out.println("\n-2- Waiting Boarding Requests (Size: "+boardingQueue.size()+"):");//Queue
        boardingQueue.printQueue();
        System.out.println("\n-3- Completed Boarding Records"); //stack
        boardingStack.printStack();

    }

    public void sortAndPrintPassengersByTicketClass(){ //this method sorts and prints passenger list
        Passenger[] passengers=passengerList.toArray();
        if(passengers.length>1){
            mergeSort(passengers,0,passengers.length-1);
        }
        System.out.println("\n ----- PASSENGERS SORTED BY TICKET CLASS ------");
        for(int i=0;i<passengers.length;i++){
            System.out.println((i+1)+". "+passengers[i]);
        }
    }

    private int getClassPriority(String ticketClass){ //getter method for ticket class
        if(ticketClass.equals("First")) return 1;
        if(ticketClass.equals("Business")) return 2;
        return 3;//It means the ticket class is ECONOMY
    }


    private void mergeSort(Passenger[] arr,int left,int right){ //merge sorting algorithm has O(nlogn) time complexity
        if(left<right){
            int mid = left+(right-left)/2;
            mergeSort(arr,left,mid);
            mergeSort(arr,mid+1,right);
            merge(arr,left,mid,right);
        }
    }

    private void merge(Passenger[] arr,int left,int mid,int right){
        int n1=mid-left+1;
        int n2=right-mid;

        Passenger[] leftArr=new Passenger[n1];
        Passenger[] rightArr=new Passenger[n2];
        for(int i=0;i<n1;i++) leftArr[i]=arr[left+i];
        for(int j=0;j<n2;j++) rightArr[j]=arr[mid+1+j];


        int i=0,j=0,k=left;
        while(i<n1&&j<n2){
            if(getClassPriority(leftArr[i].getticketClass())<=getClassPriority(rightArr[j].getticketClass())){
                arr[k++]=leftArr[i++];
            }else{
                arr[k++]=rightArr[j++];
            }

        }
        while(i<n1){
            arr[k++]=leftArr[i++];


        while(j<n2){
            arr[k++]=rightArr[j++];
           }
        }



    }




}
