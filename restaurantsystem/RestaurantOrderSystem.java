package restaurantsystem;

import java.util.Queue;

public class RestaurantOrderSystem {

    static void main(String[] args) {
        OrderQueue queue = new OrderQueue();
        queue.addorder(
                new Order(101 , "yusra" ,
                        "pizza " , 8));

        queue.addorder(
                new Order(102 , "mohamed",
                        "shuwermo" , 5));

        queue.addorder (
                new Order(103 , "sumayo" ,
                       "paasto" ,7 ));

        System.out.println("All Orders/n");

        queue.displayOders();

        System.out.println("\nFirst Order");
        System.out.println(queue.firstOrder());

        System.out.println("\nProcessing Order");
        System.out.println(queue.processOrder());

        System.out.println(
                "\nRemaining Orders: "
                        + queue.totalOders());


    }
}
