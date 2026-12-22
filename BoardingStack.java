public class BoardingStack {
    //create a node for each record
    class Node{
        BoardingRecord record;
        Node next;
        Node(BoardingRecord record){
            this.record = record;
            this.next = null;
        }
    }
    //point to thr top node
    Node top;
    //add a record to the top
    public void push(BoardingRecord record){
        Node newNode = new Node(record);
        //connect the new node to the old top
        newNode.next = top;
        //update the top
        top = newNode;
    }
    //remove and return the top record
    public BoardingRecord pop(){
        //check if the stack is empty
        if(top == null){
            return null;
        }
        //save the top record
        BoardingRecord removedRecord = top.record;
        //move to the next node
        top = top.next;
        return removedRecord;
    }
    //return the top record without removing it
    public BoardingRecord peek(){
        //chek if stack is empty
        if(top == null){
            return null;
        }
        return top.record;
    }
    //display all records in the stack
    public void printStack(){
        //check if the stack is empty
        if(top == null){
            System.out.println("Boarding stack is empty.");
            return;
        }
        Node current = top;
        //print records from top to bottom
        while(current != null){
            current.record.printRecord();
            current = current.next;
        }
    }
}
