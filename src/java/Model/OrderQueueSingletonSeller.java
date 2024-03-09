/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author User
 */
import java.util.LinkedList;
import java.util.Queue;

public class OrderQueueSingletonSeller {

    private static OrderQueueSingletonSeller instance;
    private final Queue<Order> orderQueue;
    private static double totalPriceWhenUserConfirmedForSellerInstance;

    public OrderQueueSingletonSeller() {
        // Khởi tạo queue khi lớp được tạo
        orderQueue = new LinkedList<>();
    }

    public static synchronized OrderQueueSingletonSeller getInstance() {
        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
        if (instance == null) {
            instance = new OrderQueueSingletonSeller();
        }
        return instance;
    }
    
    public static synchronized double getInstancetotalPriceWhenUserConfirmedForSellerInstance() {
        // Kiểm tra xem đã có một phiên bản của lớp hay chưa, nếu chưa thì tạo mới
        if (totalPriceWhenUserConfirmedForSellerInstance == 0) {
            return totalPriceWhenUserConfirmedForSellerInstance;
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

    public double getTotalPriceWhenUserConfirmedForSeller() {
        return totalPriceWhenUserConfirmedForSellerInstance;
    }

    public void setTotalPriceWhenUserConfirmedForSeller(double totalPrice) {
        OrderQueueSingletonSeller.totalPriceWhenUserConfirmedForSellerInstance += totalPrice;
    }

    // Thêm phương thức để reset giá trị về 0 sau khi công việc được thực hiện
    public void resetTotalPriceWhenUserConfirmedForSeller() {
        OrderQueueSingletonSeller.totalPriceWhenUserConfirmedForSellerInstance = 0;
    }
}