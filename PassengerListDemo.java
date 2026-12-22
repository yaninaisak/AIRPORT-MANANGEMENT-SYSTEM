public class PassengerListDemo {
    public static void main(String[] args){
        //create the passenger list
        PassengerList list = new PassengerList();
        //add 5 passengers
        list.addPassenger(new Passenger(101, "Yanina Isak", "TK100", "Business", 1));
        list.addPassenger(new Passenger(102, "Oleksandra Naumenko", "TK100", "Economy", 2));
        list.addPassenger(new Passenger(103, "Bohdana Svitlynets", "TK100", "First", 1));
        list.addPassenger(new Passenger(104, "Sila Cam", "TK100", "Economy", 3));
        list.addPassenger(new Passenger(105, "Asiya Yasinetskaya", "TK100", "Business", 2));
        //print all passenger
        System.out.println("All passengers: ");
        list.printList();
        //remove one passenger
        System.out.println("\nRemoving passenger with id 103:");
        list.removePassenger(103);
        //search for a passenger
        System.out.println("\nSearching for passenger with ID 104:");
        Passenger found = list.findPassenger(104);
        //chek if the passenger was found
        if(found != null){
            found.printPassenger();
        } else {
            System.out.println("Passenger not found.");
        }
        //print the final passenger list
        System.out.println("\nFinal passenger list:");
        list.printList();
    }
}

