public class BoardingRequest {
    //storing boarding request information
    int passengerId;
    String flightNumber;
    long requestTime;
    //creating a new boarding request
    public BoardingRequest(int passengerId, String flightNumber, long requestTime){
        this.passengerId = passengerId;
        this.flightNumber = flightNumber;
        this.requestTime = requestTime;
    }
    //display request information
    public void printRequest(){
        System.out.println("Passenger ID: " + passengerId + ", Flight: " + flightNumber
                + ", Request Time: " + requestTime);
    }
}
