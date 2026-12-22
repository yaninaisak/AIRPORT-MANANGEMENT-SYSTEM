public class AirportSystemDemo {
    public static void main(String[] args){
        //creating the airport system
        AirportSystem airport = new AirportSystem();
        //add 10 passengers
        airport.addPassenger(new Passenger(101,"Yanina Isak", "TK100","First",1));
        airport.addPassenger(new Passenger(102,"Oleksandra Naumenko", "TK100","Economy",2));
        airport.addPassenger(new Passenger(103,"Sila Cam", "TK100","Business",1));
        airport.addPassenger(new Passenger(104,"Asiya Yasinetskaya", "TK100","Economy",3));
        airport.addPassenger(new Passenger(105,"Bohdana Svitlynets", "TK100","Business",1));
        airport.addPassenger(new Passenger(106,"Mahmud Durmaz", "TK200","First",1));
        airport.addPassenger(new Passenger(107,"Mykhailo Fedorychka", "TK200","Business",1));
        airport.addPassenger(new Passenger(108,"Vladyslav Malanka", "TK200","Economy",3));
        airport.addPassenger(new Passenger(109,"Artem Fedorychka", "TK300","Business",2));
        airport.addPassenger(new Passenger(110,"Ihor Isak", "TK300","Economy",3));
        //add 5 boarding request
        for(int i = 1; i <= 5; i++){
            BoardingRequest request = new BoardingRequest(100 + i,
                    "TK100", System.currentTimeMillis());
            airport.addBoardingRequest(request);
        }
        //add 2 boarding records
        airport.addBoardingRecord(new BoardingRecord(201,
                "TK200", System.currentTimeMillis()));
        airport.addBoardingRecord(new BoardingRecord(202,
                "TK200", System.currentTimeMillis()));
        //print the initial system state
        System.out.println("Initial airport system:");
        airport.printSystemState();
        //process 4 boarding request
        System.out.println("\nProcessing 4 boarding requests:");
        for(int i = 0; i < 4; i++){
            airport.processBoardingRequest();
        }
        //print the final system state
        System.out.println("\nFinal airport system:");
        airport.printSystemState();
        //sort and print passengers
        airport.sortPassengerByTicketClass();
        airport.printSortedPassengers();
    }
}
