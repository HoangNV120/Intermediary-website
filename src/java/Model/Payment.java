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
public class Payment {
    private int paymentId;
    private String transactionNo;
    private double amount;
    private boolean type; // type of "+" or "-" transaction
    private String detail;
//    private ... status;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private int createdBy;//userId of user table
}
