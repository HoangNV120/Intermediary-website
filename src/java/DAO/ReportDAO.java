/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author ADMIN
 */
public class ReportDAO extends MyDAO {

    public void InsertNewReport(int createdBy, int buyerId, int sellerId, int status, String description) {
        xSql = "insert into `report`(`createdBy`, `orderId`, `buyerId`,`sellerId`, `status`, `description`)\n"
                + "values(?,?,?,?,?,?);";
        
        try{
            ps = con.prepareStatement(xSql);
            ps.setInt(1, createdBy);
            ps.setInt(2, buyerId);
            ps.setInt(3, sellerId);
            ps.setInt(4, status);
            ps.setString(5, description);
            ps.executeUpdate();
            ps.close();
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
