/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author User
 */
public class OrderQueueSingletonBuyer {

    private static OrderQueueSingletonBuyer instance;
    private final Queue<Order> orderQueue;
    private static double totalPriceWhenUserBuyManyOrderAtOneTimeInstance;

    private OrderQueueSingletonBuyer() {
        // Khởi tạo queue khi lớp được tạo
        orderQueue = new LinkedList<>();
    }

    public static synchronized OrderQueueSingletonBuyer getInstance() {
        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
        if (instance == null) {
            instance = new OrderQueueSingletonBuyer();
        }
        return instance;
    }

    public static synchronized double getInstancetotalPriceWhenUserBuyManyOrderAtOneTimeInstance() {
        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
        if (totalPriceWhenUserBuyManyOrderAtOneTimeInstance == 0) {
            return totalPriceWhenUserBuyManyOrderAtOneTimeInstance;
        }
        return 0;
    }
//
//    public void addOrder(Order order) {
//        orderQueue.add(order);
//    }

    public Queue<Order> getOrderQueue() {
        return orderQueue;
    }

    public double getTotalPriceWhenUserBuyManyOrderAtOneTime() {
        return totalPriceWhenUserBuyManyOrderAtOneTimeInstance;
    }

    public void setTotalPriceWhenUserBuyManyOrderAtOneTime(double totalPrice) {
        //cộng dồn số tiền user mua nhiều đơn vào biến này, và sau đó lấy số tiền hiện tại trên header trừ đi total cộng dồn
        OrderQueueSingletonBuyer.totalPriceWhenUserBuyManyOrderAtOneTimeInstance += totalPrice;
    }

    // Thêm phương thức để reset giá trị về 0 sau khi công việc được thực hiện
    public void resetTotalPriceWhenUserBuyManyOrderAtOneTime() {
        OrderQueueSingletonBuyer.totalPriceWhenUserBuyManyOrderAtOneTimeInstance = 0;
    }
}
