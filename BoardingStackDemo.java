public class BoardingStackDemo {
    public static void main(String[] args){
        //create a boarding stack
        BoardingStack stack = new BoardingStack();
        //add 5 boarding records
        for(int i = 1; i <= 5; i++){
            BoardingRecord record = new BoardingRecord(200 + i,
                    "TK200", System.currentTimeMillis());
            stack.push(record);
        }
        //print all records
        System.out.println("All boarding records:");
        stack.printStack();
        //show the top record
        System.out.println("\nTop record:");
        BoardingRecord topRecord = stack.peek();
        if(topRecord != null){
            topRecord.printRecord();
        }
        //remove 2 records
        System.out.println("\nRemoving 2 records:");
        for(int i = 0; i < 2; i++){
            BoardingRecord removed = stack.pop();
            if(removed != null){
                removed.printRecord();
            }
        }
        //print the remaining records
        System.out.println("\nRemaining boarding stack:");
        stack.printStack();
    }
}
