package  com.tap.model;

import java.sql.Timestamp;

public class Orders {

	
	 private int orderId;;
	 private int userId;
	 private int restaurantId;
	 private double  orderTotalAmount;
	 private Timestamp orderDate;
	 private String orderAddress;
	 private String orderPaymentMode;
	 private String orderStatus;
	 
	 public Orders() {
		// TODO Auto-generated constructor stub
	}

	 public Orders(int orderId, int userId, int restaurantId, double d, Timestamp orderDate, String orderAddress,
			String orderPaymentMode, String orderStatus) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.orderTotalAmount = d;
		this.orderDate = orderDate;
		this.orderAddress = orderAddress;
		this.orderPaymentMode = orderPaymentMode;
		this.orderStatus = orderStatus;
	 }

	 public int getOrderId() {
		 return orderId;
	 }

	 public void setOrderId(int orderId) {
		 this.orderId = orderId;
	 }

	 public int getUserId() {
		 return userId;
	 }

	 public void setUserId(int userId) {
		 this.userId = userId;
	 }

	 public int getRestaurantId() {
		 return restaurantId;
	 }

	 public void setRestaurantId(int restaurantId) {
		 this.restaurantId = restaurantId;
	 }

	 public double getOrderTotalAmount() {
		 return orderTotalAmount;
	 }

	 public void setOrderTotalAmount(double totalAmount) {
		 this.orderTotalAmount = totalAmount;
	 }

	 public Timestamp getOrderDate() {
		 return orderDate;
	 }

	 public void setOrderDate(Timestamp orderDate) {
		 this.orderDate = orderDate;
	 }

	 public String getOrderAddress() {
		 return orderAddress;
	 }

	 public void setOrderAddress(String orderAddress) {
		 this.orderAddress = orderAddress;
	 }

	 public String getOrderPaymentMode() {
		 return orderPaymentMode;
	 }

	 public void setOrderPaymentMode(String orderPaymentMode) {
		 this.orderPaymentMode = orderPaymentMode;
	 }

	 public String getOrderStatus() {
		 return orderStatus;
	 }

	 public void setOrderStatus(String orderStatus) {
		 this.orderStatus = orderStatus;
	 }

	 @Override
	 public String toString() {
		return "Orders [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId
				+ ", orderTotalAmount=" + orderTotalAmount + ", orderAddress=" + orderAddress + ", orderPaymentMode="
				+ orderPaymentMode + ", orderStatus=" + orderStatus + "]";
	 }
	 
	 
}
