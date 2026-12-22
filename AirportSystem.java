public class AirportSystem {
    //create all data structures
    PassengerList passengerList;
    BoardingQueue boardingQueue;
    BoardingStack boardingStack;
    public AirportSystem(){
        passengerList = new PassengerList();
        boardingQueue = new BoardingQueue();
        boardingStack = new BoardingStack();
    }
    //add a passenger to the system
    public void addPassenger(Passenger passenger){
        passengerList.addPassenger(passenger);
    }
    //add a boarding request to the queue
    public void addBoardingRequest(BoardingRequest request){
        boardingQueue.enqueue(request);
    }
    //add a boarding record to the stack
    public void addBoardingRecord(BoardingRecord record){
        boardingStack.push(record);
    }
    //process the first boarding request
    public void processBoardingRequest(){
        BoardingRequest request = boardingQueue.dequeue();
        if(request == null){
            System.out.println("No boarding request to process.");
            return;
        }
        //create a record for the processed request
        BoardingRecord record = new BoardingRecord(request.passengerId,
                request.flightNumber, request.requestTime);
        //save the record in the stack
        boardingStack.push(record);
        System.out.println("Processed passenger ID: " + request.passengerId);
    }
    //print all parts of the system
    public void printSystemState(){
        System.out.println("\nPassenger List:");
        passengerList.printList();
        System.out.println("\nBoarding Queue:");
        boardingQueue.printQueue();
        System.out.println("\nBoarding Stack:");
        boardingStack.printStack();
        System.out.println("\nQueue size: " + boardingQueue.size());
    }
    //sort passenger by ticket class
    public void sortPassengerByTicketClass(){
        passengerList.sortByTicketClass();
    }
    //print passenger after sorting
    public void printSortedPassengers(){
        System.out.println("\nPassengers sorted by ticket class:");
        passengerList.printList();
    }
}
