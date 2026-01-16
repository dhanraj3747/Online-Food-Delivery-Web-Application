package com.tap.daoimplme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDao;
import com.tap.model.Orderitem;
import com.tap.utility.DBconnection;

public class Orderitemdaoimpl implements OrderItemDao {

    // 🔹 SQL QUERIES
    public static final String INSERT_ORDER_ITEM =
        "insert into orderitems (orderid, orderitemname, quantity, totalprice) values (?,?,?,?)";

    public static final String GET_ORDER_ITEM_BY_ID =
        "select * from orderitems where orderitemid=?";

    public static final String GET_ITEMS_BY_ORDER_ID =
        "select * from orderitems where orderid=?";

    public static final String GET_ALL_ORDER_ITEMS =
        "select * from orderitems";

    public static final String UPDATE_ITEM_QUANTITY =
        "update orderitems set quantity=? where orderitemid=?";

    public static final String DELETE_ORDER_ITEM =
        "delete from orderitems where orderitemid=?";

    // 🔹 INSERT ORDER ITEM
    @Override
    public int addOrderItem(Orderitem item) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_ORDER_ITEM)) {

            pstmt.setInt(1, item.getOrderId());
            pstmt.setString(2, item.getOrderitemName());
            pstmt.setInt(3, item.getOrderitemQuantity());
            pstmt.setDouble(4, item.getOrderitemTotalPrice());

            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 GET ORDER ITEM BY ID
    @Override
    public Orderitem getOrderItemById(int orderItemId) {

        Orderitem item = null;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ORDER_ITEM_BY_ID)) {

            pstmt.setInt(1, orderItemId);
            ResultSet res = pstmt.executeQuery();

            if (res.next()) {
                item = new Orderitem(
                    res.getInt("orderitemid"),
                    res.getInt("orderid"),
                    res.getString("orderitemname"),
                    res.getInt("quantity"),
                    res.getInt("totalprice")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }

    // 🔹 GET ITEMS BY ORDER ID
    @Override
    public List<Orderitem> getItemsByOrderId(int orderId) {

        List<Orderitem> list = new ArrayList<>();

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ITEMS_BY_ORDER_ID)) {

            pstmt.setInt(1, orderId);
            ResultSet res = pstmt.executeQuery();

            while (res.next()) {
                Orderitem item = new Orderitem(
                    res.getInt("orderitemid"),
                    res.getInt("orderid"),
                    res.getString("orderitemname"),
                    res.getInt("quantity"),
                    res.getInt("totalprice")
                );

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 GET ALL ORDER ITEMS
    @Override
    public List<Orderitem> getAllOrderItems() {

        List<Orderitem> list = new ArrayList<>();

        try (Connection con = DBconnection.getconnection();
             Statement stmt = con.createStatement()) {

            ResultSet res = stmt.executeQuery(GET_ALL_ORDER_ITEMS);

            while (res.next()) {
                Orderitem item = new Orderitem(
                    res.getInt("orderitemid"),
                    res.getInt("orderid"),
                    res.getString("orderitemname"),
                    res.getInt("quantity"),
                    res.getInt("totalprice")
                );

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 UPDATE QUANTITY
    @Override
    public int updateQuantity(int quantity, int orderItemId) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_ITEM_QUANTITY)) {

            pstmt.setInt(1, quantity);
            pstmt.setInt(2, orderItemId);

            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 DELETE ORDER ITEM
    @Override
    public int deleteOrderItem(int orderItemId) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_ORDER_ITEM)) {

            pstmt.setInt(1, orderItemId);
            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }


}
