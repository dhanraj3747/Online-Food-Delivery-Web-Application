package com.tap.daoimplme;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrdersDao;
import com.tap.model.Orders;
import com.tap.utility.DBconnection;

public class OrdersDaoImpl implements OrdersDao{

    // 🔹 SQL QUERIES
    public static final String INSERT_ORDER =
        "insert into orders (userid, restaurantid, totalamount, orderdate, address, paymentmode, status) " +
        "values (?,?,?,?,?,?,?)";

    public static final String GET_ORDER_BY_ID =
        "select * from orders where orderid=?";

    public static final String GET_ALL_ORDERS =
        "select * from orders";
    public static final String UPDATE_ORDER_STATUS =
        "update orders set status=? where orderid=?";

    public static final String DELETE_ORDER =
        "delete from orders where orderid=?";

    // 🔹 INSERT ORDER
    
    @Override
    public int addOrder(Orders order) {


        int orderId =0;;
		try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(INSERT_ORDER,Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setInt(1, order.getUserId());
            pstmt.setInt(2, order.getRestaurantId());
            pstmt.setDouble(3, order.getOrderTotalAmount());
            pstmt.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
            pstmt.setString(5, order.getOrderAddress());
            pstmt.setString(6, order.getOrderPaymentMode());
            pstmt.setString(7, order.getOrderStatus());

           int   x = pstmt.executeUpdate();

            
            
            
            ResultSet genKey =  pstmt.getGeneratedKeys();
            
            	if(genKey.next()) {
            		
            		orderId =genKey.getInt(1);
            		
            	}
            	
            	
            	
            
            
        } catch (Exception e) {
            e.printStackTrace();
        }

        return orderId;
    }

    // 🔹 GET ORDER BY ID
    @Override
    public Orders getOrderById(int orderId) {

        Orders order = null;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(GET_ORDER_BY_ID)) {

            pstmt.setInt(1, orderId);
            ResultSet res = pstmt.executeQuery();

            if (res.next()) {
                order = new Orders(
                    res.getInt("orderid"),
                    res.getInt("userid"),
                    res.getInt("restaurantid"),
                    res.getDouble("totalamount"),
                    res.getTimestamp("orderdate"),
                    res.getString("address"),
                    res.getString("paymentmode"),
                    res.getString("status")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    // 🔹 GET ALL ORDERS
    @Override
    public List<Orders> getAllOrders() {

        List<Orders> list = new ArrayList<>();

        try (Connection con = DBconnection.getconnection();
             Statement stmt = con.createStatement()) {

            ResultSet res = stmt.executeQuery(GET_ALL_ORDERS);

            while (res.next()) {
                Orders order = new Orders(
                    res.getInt("orderid"),
                    res.getInt("userid"),
                    res.getInt("restaurantid"),
                    res.getInt("totalamount"),
                    res.getTimestamp("orderdate"),
                    res.getString("address"),
                    res.getString("paymentmode"),
                    res.getString("status")
                );

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // 🔹 UPDATE ORDER STATUS
    @Override
    public int updateOrderStatus(String status, int orderId) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(UPDATE_ORDER_STATUS)) {

            pstmt.setString(1, status);
            pstmt.setInt(2, orderId);

            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }

    // 🔹 DELETE ORDER
    @Override
    public int deleteOrder(int orderId) {

        int x = 0;

        try (Connection con = DBconnection.getconnection();
             PreparedStatement pstmt = con.prepareStatement(DELETE_ORDER)) {

            pstmt.setInt(1, orderId);
            x = pstmt.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return x;
    }
}
