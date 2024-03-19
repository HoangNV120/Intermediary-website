/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Timestamp;

/**
 *
 * @author ADMIN
 */
public class Withdraw {

    private int id, status, createdBy;
    private double withdrawAmount;
    private String bankAccountName, bankAccountNumber, bankName, response;
    private boolean isCancelled;
    private Timestamp createdAt, updatedAt;

    public Withdraw() {
    }

    public Withdraw(int id, int status, int createdBy, double withdrawAmount, String bankAccountName, String bankAccountNumber, String bankName, String response, boolean isCancelled, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.status = status;
        this.createdBy = createdBy;
        this.withdrawAmount = withdrawAmount;
        this.bankAccountName = bankAccountName;
        this.bankAccountNumber = bankAccountNumber;
        this.bankName = bankName;
        this.response = response;
        this.isCancelled = isCancelled;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
    
   
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    public double getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(double withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }

    public String getBankAccountName() {
        return bankAccountName;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public boolean isIsCancelled() {
        return isCancelled;
    }

    public void setIsCancelled(boolean isCancelled) {
        this.isCancelled = isCancelled;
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

    @Override
    public String toString() {
        return "Withdraw{" + "id=" + id + ", status=" + status + ", createdBy=" + createdBy + ", withdrawAmount=" + withdrawAmount + ", bankAccountName=" + bankAccountName + ", bankAccountNumber=" + bankAccountNumber + ", bankName=" + bankName + ", response=" + response + ", isCancelled=" + isCancelled + ", createdAt=" + createdAt + ", updatedAt=" + updatedAt + '}';
    }

    
}
