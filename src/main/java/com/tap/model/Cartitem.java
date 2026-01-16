package com.tap.model;

public class Cartitem {

	
	
	private int itemId;
	private String name;
	private int quantity;
	private double  price;

	
	



	public Cartitem(int itemId,  int quantity, String name, double menuItemPrice) {
		
		

	this.itemId = itemId;
	this.quantity = quantity;
	this.name = name;
	this.price = menuItemPrice;

}





	public Cartitem(int itemId2, int quantity2, String itemMenuName, Double menuItemPrice) {
		// TODO Auto-generated constructor stub
	}





	public int getItemId() {
		return itemId;
	}



	public void setItemId(int itemId) {
		this.itemId = itemId;
	}



	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getQuantity() {
		return quantity;
	}



	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}



	public double getPrice() {
		return price;
	}



	public double getTotalPrice() {
	   return  price*quantity;
	}
	
	
	
	
	 
	
	
	
}


