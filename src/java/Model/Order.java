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

    private String id;
    private int createdBy; //userId of user table
    private double totalPrice;//phi san pham + phi giao dich (ben chiu phi)
    private int status;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    private String productname;
    private String productcontact;
    private int isPrivate;
    private double productprice;
    private boolean feePayer;
    private double transactionfee;
    private double truemoney;
    private String type;
    private String hiddenField;
    private int productCreatedBy;

    public Order() {
    }

    public Order(String id, int createdBy, double totalPrice, int status, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.createdBy = createdBy;
        this.totalPrice = totalPrice;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }


    public Order(String id,String productname, String hiddenField,int status, int productCreatedBy, String productcontact, int isPrivate, double productprice,boolean feePayer, double transactionfee, double totalPrice,  String type,  Timestamp createdAt, Timestamp updatedAt    ) {
        this.id = id;
        this.totalPrice = totalPrice;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.productname = productname;
        this.productcontact = productcontact;
        this.isPrivate = isPrivate;
        this.productprice = productprice;
        this.feePayer = feePayer;
        this.transactionfee = transactionfee;
        this.type = type;
        this.hiddenField = hiddenField;
        this.productCreatedBy = productCreatedBy;
    }

    public Order(String id, String productname, int status, int createdBy, String productcontact, int isPrivate, String hiddenField, double productprice, boolean feePayer, double transactionfee, double totalPrice, double truemoney, String type, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.hiddenField = hiddenField;
        this.createdBy = createdBy;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.productname = productname;
        this.productcontact = productcontact;
        this.isPrivate = isPrivate;
        this.productprice = productprice;
        this.feePayer = feePayer;
        this.type = type;
        this.sellername = sellername;
    }

    public String getSellername() {
        return sellername;
    }

    public void setSellername(String sellername) {
        this.sellername = sellername;
    }

    
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }


    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    public Timestamp getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getProductname() {
        return productname;
    }

    public void setProductname(String productname) {
        this.productname = productname;
    }

    public String getProductcontact() {
        return productcontact;
    }

    public void setProductcontact(String productcontact) {
        this.productcontact = productcontact;
    }

    public int getIsPrivate() {
        return isPrivate;
    }

    public void setIsPrivate(int isPrivate) {
        this.isPrivate = isPrivate;
    }

    public double getProductprice() {
        return productprice;
    }

    public void setProductprice(double productprice) {
        this.productprice = productprice;
    }

    public boolean isFeePayer() {
        return feePayer;
    }

    public void setFeePayer(boolean feePayer) {
        this.feePayer = feePayer;
    }

    public double getTransactionfee() {
        return transactionfee;
    }

    public void setTransactionfee(double transactionfee) {
        this.transactionfee = transactionfee;
    }

    public double getTruemoney() {
        return truemoney;
    }

    public void setTruemoney(double truemoney) {
        this.truemoney = truemoney;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getHiddenField() {
        return hiddenField;
    }

    public void setHiddenField(String hiddenField) {
        this.hiddenField = hiddenField;
    }

    public int getProductCreatedBy() {
        return productCreatedBy;
    }

    public void setProductCreatedBy(int productCreatedBy) {
        this.productCreatedBy = productCreatedBy;
    }

    @Override
    public String toString() {
        return "Order{" + "id=" + id + ", createdBy=" + createdBy + ", totalPrice=" + totalPrice + ", status=" + status + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + ", productname=" + productname + ", productcontact=" + productcontact + ", isPrivate=" + isPrivate + ", productprice=" + productprice + ", feePayer=" + feePayer + ", transactionfee=" + transactionfee + ", truemoney=" + truemoney + ", type=" + type + ", hiddenField=" + hiddenField + ", productCreatedBy=" + productCreatedBy + '}';
    }

   


}
