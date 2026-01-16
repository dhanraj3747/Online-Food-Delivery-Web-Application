package com.tap.model;

public class Orderitem {

	
	private int orderitemId;
	private int orderId;
	private String orderitemName;
	private int orderitemQuantity;
	private double orderitemTotalPrice;
	
	public Orderitem() {
		// TODO Auto-generated constructor stub
	}

	public Orderitem(int orderitemId, int orderId, String orderitemName, int orderitemQuantity,
			int orderitemTotalPrice) {
		super();
		this.orderitemId = orderitemId;
		this.orderId = orderId;
		this.orderitemName = orderitemName;
		this.orderitemQuantity = orderitemQuantity;
		this.orderitemTotalPrice = orderitemTotalPrice;
	}

	public int getOrderitemId() {
		return orderitemId;
	}

	public void setOrderitemId(int orderitemId) {
		this.orderitemId = orderitemId;
	}

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public String getOrderitemName() {
		return orderitemName;
	}

	public void setOrderitemName(String orderitemName) {
		this.orderitemName = orderitemName;
	}

	public int getOrderitemQuantity() {
		return orderitemQuantity;
	}

	public void setOrderitemQuantity(int orderitemQuantity) {
		this.orderitemQuantity = orderitemQuantity;
	}

	public double getOrderitemTotalPrice() {
		return orderitemTotalPrice;
	}

	public void setOrderitemTotalPrice(int orderitemTotalPrice) {
		this.orderitemTotalPrice = orderitemTotalPrice;
	}

	@Override
	public String toString() {
		return "Ordersitems [orderitemId=" + orderitemId + ", orderId=" + orderId + ", orderitemName=" + orderitemName
				+ ", orderitemQuantity=" + orderitemQuantity + ", orderitemTotalPrice=" + orderitemTotalPrice + "]";
	}

	public void setOrderitemTotalPrice(double totalPrice) {
		// TODO Auto-generated method stub
		
	}

	public void setOrderitemTotalPrice1(double totalPrice) {
		// TODO Auto-generated method stub
		
	}

	
	
}
