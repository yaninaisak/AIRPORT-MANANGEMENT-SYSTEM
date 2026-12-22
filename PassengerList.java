public class PassengerList {
    //create a node for each passenger
    class Node{
        Passenger passenger;
        Node next;
        Node(Passenger passenger){
            this.passenger = passenger;
            this.next = null;
        }
    }
    //point to the first node
    Node head;
    //add passenger to the list
    public void addPassenger(Passenger p){
        Node newNode = new Node(p);
        //check if the list is empty
        if(head == null){
            head = newNode;
            return;
        }
        //go to the last node
        Node current = head;
        while(current.next != null){
            current = current.next;
        }
        //add the new node at the end
        current.next = newNode;
    }
    //remove passenger by id
    public void removePassenger(int id){
        //check if the list is empty
        if(head == null){
            System.out.println("Passenger list is empty.");
            return;
        }
        //chek if the first passenger should be removed
        if(head.passenger.passengerId == id){
            //skip the node that should be removed
            head = head.next;
            System.out.println("Passenger removed.");
            return;
        }
        //search for the passenger
        Node current = head;
        while(current.next != null){
            if(current.next.passenger.passengerId == id){
                //skip the node that should be removed
                current.next = current.next.next;
                System.out.println("Passenger removed.");
                return;
            }
            current = current.next;
        }
        System.out.println("Passenger not found.");
    }
    //find a passenger by id
    public Passenger findPassenger(int id){
        Node current = head;
        //chek each node in the list
        while(current != null){
            if(current.passenger.passengerId == id){
                return current.passenger;
            }
            current = current.next;
        }
        return null;
    }
    //sort passenger by ticket class
    public void sortByTicketClass(){
        //checking if the list is empty
        if(head == null || head.next == null){
            return;
        }
        boolean swapped;
        do{
            swapped = false;
            Node current = head;
            while (current.next != null){
                int first = getTicketClassOrder(current.passenger.ticketClass);
                int second = getTicketClassOrder(current.next.passenger.ticketClass);
                if(first > second){
                    Passenger temp = current.passenger;
                    current.passenger = current.next.passenger;
                    current.next.passenger = temp;
                    swapped = true;
                }
                current = current.next;
            }
        }while (swapped);
    }
    //return the order of each ticket class
    private int getTicketClassOrder(String ticketClass){
        if(ticketClass.equalsIgnoreCase("Economy")){
            return 1;
        } else if (ticketClass.equalsIgnoreCase("Business")) {
            return 2;
        } else if (ticketClass.equalsIgnoreCase("First")) {
            return 3;
        }
        return 4;
    }
    //print all passenger
    public void printList(){
        //check if the list is empty
        if(head == null){
            System.out.println("Passenger list is empty");
            return;
        }
        Node current = head;
        //go through the list and print each passenger
        while (current != null){
            current.passenger.printPassenger();
            current = current.next;
        }
    }
}
