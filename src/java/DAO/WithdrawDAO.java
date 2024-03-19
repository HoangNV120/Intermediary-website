/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Withdraw;
import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class WithdrawDAO extends MyDAO {

    ArrayList<Withdraw> list = new ArrayList();

    public ArrayList<Withdraw> loadWithDraw() {
        xSql = "select * from Withdraw";

        try {
            ps = con.prepareStatement(xSql);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Withdraw(rs.getInt(1), rs.getInt(2), rs.getInt(10), rs.getDouble(3), rs.getString(5), rs.getString(4), rs.getString(6), rs.getString(7), rs.getBoolean(8), rs.getTimestamp(9), rs.getTimestamp(11)));
            }
            ps.close();
        } catch (Exception e) {
        }
        return list;
    }

    public ArrayList<Withdraw> loadWithDrawById(int id) {
        xSql = "select * from Withdraw\n"
                + "where createdBy = ?";
        try {
            ps = con.prepareStatement(xSql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Withdraw(rs.getInt(1), rs.getInt(2), rs.getInt(10), rs.getDouble(3), rs.getString(5), rs.getString(4), rs.getString(6), rs.getString(7), rs.getBoolean(8), rs.getTimestamp(9), rs.getTimestamp(11)));
            }
        } catch (Exception e) {
        }
        return list;
    }

    public static void main(String[] args) {
        WithdrawDAO dao = new WithdrawDAO();
        ArrayList<Withdraw> list = dao.loadWithDrawById(2);
        for (Withdraw withdraw : list) {
            System.out.println(withdraw);
        }
    }
}
