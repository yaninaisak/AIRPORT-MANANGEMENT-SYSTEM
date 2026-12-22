public class BoardingQueueDemo {
    public static void main(String[] args){
        //create a boarding queue
        BoardingQueue queue = new BoardingQueue();
        //add 8 boarding request
        for(int i = 1; i <= 8; i++){
            BoardingRequest request = new BoardingRequest(100 + i,
                    "TK100", System.currentTimeMillis());
            queue.enqueue(request);
        }
        //print all request
        System.out.println("All boarding requests: ");
        queue.printQueue();
        //process 3 passenger
        for(int i = 0; i < 3; i++){
            BoardingRequest removed = queue.dequeue();
            if(removed != null){
                removed.printRequest();
            }
        }
        //print the remaining queue
        System.out.println("\nRemaining boarding queue:");
        queue.printQueue();
        //print the queue size
        System.out.println("\nQueue size: " + queue.size());
    }
}
