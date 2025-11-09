import java.util.LinkedList;

class LinkedListDSA{
    public static void main(String[] args){
        LinkedList<String> LL=new LinkedList<String>();
        System.out.println("Linked List Using Collections Framework");
        System.out.println();

        System.out.println("inserting a data");
        LL.add("karnataka");
        LL.add("Kerala");
        LL.add("Chennai");
        LL.add("Goa");
        System.out.println(LL);
        System.out.println();

        System.out.println("inserting into specific index using add method");
       //System.out.println(LL);
        LL.add(1,"Andra Pradesh");
        System.out.println(LL);
        System.out.println();

        System.out.println("Update the data using set method");
        LL.set(1,"Telangana");
        System.out.println(LL);
        System.out.println();

        System.out.println("removing index 2");
        LL.remove(2);
        System.out.println(LL);
        System.out.println();

        System.out.println("iterate using for loop");
        for(String state:LL){
            System.out.println(state);
        }
    }
}