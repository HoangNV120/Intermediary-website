/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Timestamp;
import java.util.Date;


/**
 *
 * @author User
 */
public class Product {
    private String productId;
    private String topic;
    private String name;
    private String description;
    private boolean feePayer;
    private int isPrivate;
    private String hiddenField;
    private double price;
    private String contact;
    private boolean isDeleted;
    private int createdBy; //userId of user table
    private Timestamp createdAt;
    private Timestamp updatedAt;
    private Timestamp deletedAt;
}

