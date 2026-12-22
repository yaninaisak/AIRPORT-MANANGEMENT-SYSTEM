public class BoardingQueue {
    //creat a node for each request
    class Node{
        BoardingRequest request;
        Node next;
        Node(BoardingRequest request){
            this.request = request;
            this.next = null;
        }
    }
    Node front;
    Node rear;
    int count;
    //add a request to the end of the queue
    public void enqueue(BoardingRequest request){
        Node newNode = new Node(request);
        //check if the queue is empty
        if(rear == null){
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }
    //remove and return the first request
    public BoardingRequest dequeue(){
        //chek if the queue is empty
        if(front == null){
            return null;
        }
        //save the first request
        BoardingRequest removedRequest = front.request;
        //move front to the next node
        front = front.next;
        //chek if the queue is now empty
        if(front == null){
            rear = null;
        }
        count--;
        return removedRequest;
    }
    //return the number of request
    public int size(){
        return count;
    }
    //print all request in the queue
    public void printQueue(){
        //chek if the queue is empty
        if(front == null){
            System.out.println("Boarding queue is empty.");
            return;
        }
        Node current = front;
        //print request from front to rear
        while(current != null){
            current.request.printRequest();
            current = current.next;
        }
    }
}
