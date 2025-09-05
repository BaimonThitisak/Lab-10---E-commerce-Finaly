/*
 * Subject (publisher) ที่คอยแจ้งข่าวสาร
 */

import java.util.ArrayList;
import java.util.List;

public class OrderProcessor {
    private final List<OrderObserver> observers = new ArrayList<>();

    public void registor(OrderObserver observer){
        observers.add(observer);
    }
    public void unregistor(OrderObserver observer){
        observers.remove(observer);
    }
    public void notifyObservers(Order order){
        for(OrderObserver observer : observers){
            observer.update(order);
        }

    }
    public void processOrder(Order order) {
        System.out.println("\nProcessing order"+order.orderId()+"...");
        //...ตรรกะการประมวลผลคำสั่งซื้ออื่นๆ...
        System.out.println("Oeder processed successfully.");

        //แจ้งเตือนผู้ติดตามทั้งหมด
        notifyObservers(order);
    }
}
