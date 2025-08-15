public class LinkedList {
    Node head;
    Node tail;

    public LinkedList(int headValue) {
        this.head = new Node(headValue);
        this.tail = head;
    }

    public Node getHead() {
        return head;
    }
    public Node getTail(){
        return tail;
    }

    /**
     * addNum
     * The function gets a list and adds a number to that list.
     * If the list is 1 --> 2 --> 3 ,and we want to add the number 4 to the list;
     * After adding the number 4 the list will look like this 1 --> 2 --> 3 --> 4
     */
    public void addNum(int num) {
        Node n = new Node(num); // The node we want to add to the list;
       tail.setNext(n);
       tail = n;
    }

    public int getNumByIndex(int index) {
        Node pointer = head;
        int i = 1;
        while (i < index) {
            if (pointer == null) {
                System.out.println("Index is bigger then the array length");
                return -1;
            }
            pointer = pointer.getNext();
            i += 1;
        }
        return pointer.getValue();
    }

    public void mergeLists(LinkedList l2){
        this.tail.setNext(l2.getHead());
        this.tail = l2.getTail();
    }

    public String toString() {
        String s = "head -- > ";
        Node pointer = head;
        while (pointer != null) {
            s += pointer.getValue() + " ---> ";
            pointer = pointer.getNext();
        }
        s += "null";
        return s;
    }

    public static void main(String[] args) {
        LinkedList l1 = new LinkedList(1);
        l1.addNum(2);
        l1.addNum(3);
        l1.addNum(4);
        l1.addNum(5);
        System.out.println("List l1 = " + l1);

        LinkedList l2 = new LinkedList(6);
        l2.addNum(7);
        l2.addNum(8);
        l2.addNum(9);
        l2.addNum(10);
        System.out.println("List l2 = " + l2);
        l1.mergeLists(l2); 
        System.out.println(l1);

    }

}
