/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Timestamp;

/**
 *
 * @author User
 */
public class Order {
    private String orderId;
    private int createdBy; //userId of user table
    private double totalPrice;
    private boolean status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
}
