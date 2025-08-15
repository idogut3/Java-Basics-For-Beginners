public class ArrayList {
    private int[] a;
    private int pointer;

    public ArrayList() { //Constructor
        this.a = new int[5];
        pointer = 0;
    }

    public ArrayList(int initialLength) { //Constructor
        this.a = new int[initialLength];
        pointer = 0;
    }

    public int[] getArr() {
        return a;
    }

    public int getPointer() {
        return pointer;
    }

    public int getArrayLength() {
        return a.length;
    }

    public String toString() {
        String s = "[";
        int temp;
        for (int i = 0; i < a.length; i++) {
            temp = a[i];
            if (temp == 0) {
                s += "null, ";
            } else {
                s += a[i] + " ,";
            }
        }
        s = s.substring(0, s.length() - 2);
        s += "]";
        return s;
    }

    public void addNum(int num) {
        if (pointer == a.length) {// We already used all the available storage in the array;
            int[] copy = new int[a.length * 2]; // We create a new array double the size in order to increase our storage;
            for (int i = 0; i < pointer; i++) { // We copy our saved numbers from our previous array;
                copy[i] = a[i];
            }
            this.a = copy; // We set the copied array as our current array (All we did here is double the size of our array);
        }
        a[pointer] = num;
        pointer += 1;
    }

    public int getNumByIndex(int i) {
        if (i >= a.length) {
            System.out.println("The index given is out of our array bounds");
            return -1;
        } else {
            return a[i];
        }
    }

    /**
     * MergeArrays
     * This function gets activated by an ArrayList object, and also gets another ArrayList as a param.
     * It returns a new ArrayList object that contains all the values in both of the arrays values with NO empty spaces in between values in the list;
     * Example :
     * l1 = [1,1,1,5,null,null,null,null];
     * l2 = [2,2,2,2,null, null ,null];
     * If the function get activated by l1 and gets l2 as a param it returns the ArrayList [1,1,1,5,2,2,2,2,null,null,null,null,null,null,null];
     * <p>
     * Run time complexity : O(n);
     */

    public ArrayList mergeArrays(ArrayList l2) {
        int mergedLength = this.a.length + l2.getArrayLength();
        ArrayList mergedArray = new ArrayList(mergedLength);
        for (int i = 0; i < this.pointer; i++) {
            mergedArray.addNum(this.a[i]);
        }
        for (int i = 0; i < l2.getPointer(); i++) {
            mergedArray.addNum(l2.getNumByIndex(i)); // We need to call the getNumByIndex function here because we wouldn't be able to access the array attribute of the object l2;
        }
        return mergedArray;
    }

    public static void main(String[] args) {
        ArrayList l1 = new ArrayList(8);
        l1.addNum(1);
        l1.addNum(1);
        l1.addNum(1);
        l1.addNum(5);
        ArrayList l2 = new ArrayList(7);
        l2.addNum(2);
        l2.addNum(2);
        l2.addNum(2);
        l2.addNum(2);
        System.out.println("l1 = ");
        System.out.print(l1);
        System.out.println();
        System.out.println(" l2 = ");
        System.out.print(l2);
        System.out.println();
        System.out.println("The merged array = ");
        ArrayList l3 = l1.mergeArrays(l2);
        System.out.print(l3);
    }
}
