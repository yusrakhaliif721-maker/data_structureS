package restaurantsystem;

import java.util.LinkedList;
import java.util.Queue;

public class OrderQueue {
    Queue<Order> orders = new LinkedList<>();

    public void  addorder(Order order){
        orders.add(order);

    }
    public  Order processOrder(){
        return orders.poll();
    }

    public  Order firstOrder(){
        return orders.peek();
    }
    public  int totalOders(){
        return  orders.size();
    }
    public void displayOders(){
        if (orders.isEmpty()){
            System.out.println("NO ORDERS");
            return;
        }
        for (Order order : orders){
            System.out.println(order);
        }

    }



    }

