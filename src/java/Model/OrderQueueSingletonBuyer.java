/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class OrderQueueSingletonBuyer {

    private static OrderQueueSingletonBuyer instance;
    private final Map<String, Queue<Order>> orderQueueMap;
    private final Map<String, Double> totalPriceMap;

    private OrderQueueSingletonBuyer() {
        orderQueueMap = new HashMap<>();
        totalPriceMap = new HashMap<>();
    }

    public static synchronized OrderQueueSingletonBuyer getInstance() {
        if (instance == null) {
            instance = new OrderQueueSingletonBuyer();
        }
        return instance;
    }

    public synchronized void addOrder(String buyerName, Order order) {
        Queue<Order> orderQueue = orderQueueMap.getOrDefault(buyerName, new LinkedList<>());
        orderQueue.add(order);
        orderQueueMap.put(buyerName, orderQueue);
        
        double totalPrice = totalPriceMap.getOrDefault(buyerName, 0.0);
        totalPrice += order.getTotalPrice();
        totalPriceMap.put(buyerName, totalPrice);
    }

    public synchronized Map<String, Queue<Order>> getOrderQueueMap() {
        return orderQueueMap;
    }

    public synchronized Map<String, Double> getTotalPriceMap() {
        return totalPriceMap;
    }

    public synchronized double getTotalPriceForBuyer(String buyerName) {
        return totalPriceMap.getOrDefault(buyerName, 0.0);
    }

    public synchronized void resetTotalPriceForBuyer(String buyerName) {
        totalPriceMap.put(buyerName, 0.0);
    }

    // Các phương thức khác như getter/setter cho instance của lớp singleton có thể được thêm vào ở đây.
}


//import java.util.LinkedList;
//import java.util.Queue;
//
///**
// *
// * @author User
// */
//public class OrderQueueSingletonBuyer {
//
//    private static OrderQueueSingletonBuyer instance;
//    private final Queue<Order> orderQueue;
//    private static double totalPriceWhenUserBuyManyOrderAtOneTimeInstance;
//
//    private OrderQueueSingletonBuyer() {
//        // Khởi tạo queue khi lớp được tạo
//        orderQueue = new LinkedList<>();
//    }
//
//    public static synchronized OrderQueueSingletonBuyer getInstance() {
//        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
//        if (instance == null) {
//            instance = new OrderQueueSingletonBuyer();
//        }
//        return instance;
//    }
//
//    public static synchronized double getInstancetotalPriceWhenUserBuyManyOrderAtOneTimeInstance() {
//        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
//        if (totalPriceWhenUserBuyManyOrderAtOneTimeInstance == 0) {
//            return totalPriceWhenUserBuyManyOrderAtOneTimeInstance;
//        }
//        return 0;
//    }
////
////    public void addOrder(Order order) {
////        orderQueue.add(order);
////    }
//
//    public Queue<Order> getOrderQueue() {
//        return orderQueue;
//    }
//
//    public double getTotalPriceWhenUserBuyManyOrderAtOneTime() {
//        return totalPriceWhenUserBuyManyOrderAtOneTimeInstance;
//    }
//
//    public void setTotalPriceWhenUserBuyManyOrderAtOneTime(double totalPrice) {
//        //cộng dồn số tiền user mua nhiều đơn vào biến này, và sau đó lấy số tiền hiện tại trên header trừ đi total cộng dồn
//        OrderQueueSingletonBuyer.totalPriceWhenUserBuyManyOrderAtOneTimeInstance += totalPrice;
//    }
//
//    // Thêm phương thức để reset giá trị về 0 sau khi công việc được thực hiện
//    public void resetTotalPriceWhenUserBuyManyOrderAtOneTime() {
//        OrderQueueSingletonBuyer.totalPriceWhenUserBuyManyOrderAtOneTimeInstance = 0;
//    }
//}
