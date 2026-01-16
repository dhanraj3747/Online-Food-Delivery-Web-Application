package com.tap.dao;

import java.util.List;

import com.tap.model.Orderitem;

public interface OrderItemDao {

    int addOrderItem(Orderitem item);

    Orderitem getOrderItemById(int orderItemId);

    List<Orderitem> getItemsByOrderId(int orderId);

    List<Orderitem> getAllOrderItems();

    int updateQuantity(int quantity, int orderItemId);

    int deleteOrderItem(int orderItemId);
}
