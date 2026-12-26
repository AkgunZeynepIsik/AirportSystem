package airport;

public class BoardingStackDemo {
    public static void main(String[] args) {
        BoardingStack stack = new BoardingStack();//We created a new stack for boarding records
        long baseTime=System.currentTimeMillis();//currentTimeMillis() returns the current time in milliseconds since January 1, 1970 (UTC)





        System.out.println("\n<<<<<<< Adding 5 Boarding Records >>>>>>>");//Adding 5 boarding records
        stack.push(new BoardingRecord(20,"AF11",baseTime+1000));
        stack.push(new BoardingRecord(30,"AF10",baseTime+2000));
        stack.push(new BoardingRecord(40,"AF13",baseTime+3000));
        stack.push(new BoardingRecord(50,"AF11",baseTime+4000));
        stack.push(new BoardingRecord(60,"AF16",baseTime+5000));

        System.out.println("Top Record: "+stack.peek());//Access the top of the stack

        System.out.println("\n<<<<<<< Removing 2 Boarding Records >>>>>>>");//LIFO
        System.out.println("Removed: " + stack.pop()); //Show the removed
        System.out.println("Removed: " + stack.pop());


        System.out.println("\n<<<<<<< Remaining Boarding Stack >>>>>>>");


        stack.printStack();//Printing the remaining stack

    }
}
