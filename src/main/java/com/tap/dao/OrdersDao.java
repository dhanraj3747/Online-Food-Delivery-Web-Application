package com.tap.dao;

import java.util.List;

import com.tap.model.Orders;


public interface OrdersDao {

    int addOrder(Orders order);

    Orders getOrderById(int orderId);

    List<Orders> getAllOrders();

    int updateOrderStatus(String status, int orderId);

    int deleteOrder(int orderId);
}
