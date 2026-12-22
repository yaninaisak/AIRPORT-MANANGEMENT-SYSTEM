public class Passenger {
    //store passenger information
    int passengerId;
    String name;
    String flightNumber;
    String ticketClass;
    int boardingGroup;
    //creating a passenger with given information
    public Passenger(int passengerId, String name, String flightNumber, String ticketClass, int boardingGroup){
        this.passengerId = passengerId;
        this.name = name;
        this.flightNumber = flightNumber;
        this.ticketClass = ticketClass;
        this.boardingGroup = boardingGroup;
    }
    //displaying passenger information
    public void printPassenger(){
        System.out.println("Id: " + passengerId + ", Name: " + name + ", Flight: " + flightNumber +
                ", Ticket Class: " + ticketClass + ", Boarding Group: " + boardingGroup);
    }
}
