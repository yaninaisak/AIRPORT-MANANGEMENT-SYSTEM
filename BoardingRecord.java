public class BoardingRecord {
    //store boarding record information
    int passengerId;
    String flightNumber;
    long requestTime;
    //create a new boarding record
    public BoardingRecord(int passengerId,String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
    //display the record information
    public void printRecord(){
        System.out.println("Passenger ID: " + passengerId + ", Flight: " + flightNumber
                + ", Request Time: " + requestTime);
    }
}
