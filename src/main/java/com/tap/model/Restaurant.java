package com.tap.model;



public class Restaurant{

	
	private int restaurantId;
	private String restName;
	private int restAdminId;
	private String restAddress;
	private String restCuisineType;
	private String restRatings;
	private String  restDeliveryTime;
	private String  restImageUrl; 
	private String restIsAvaialable;
	
	

	public Restaurant(int restaurantId, String restName, int restAdminId, String restAddress, String restCuisineType,
			String restRatings, String restDeliveryTime, String restImageUrl, String restIsAvaialable) {
		super();
		this.restaurantId = restaurantId;
		this.restName = restName;
		this.restAdminId = restAdminId;
		this.restAddress = restAddress;
		this.restCuisineType = restCuisineType;
		this.restRatings = restRatings;
		this.restDeliveryTime = restDeliveryTime;
		this.restImageUrl = restImageUrl;
		this.restIsAvaialable = restIsAvaialable;
	}
	
	public Restaurant(String restName, int restAdminId, String restAddress, String restCuisineType, String restRatings,
			String restDeliveryTime, String restImageUrl, String restIsAvaialable) {
		super();
		this.restName = restName;
		this.restAdminId = restAdminId;
		this.restAddress = restAddress;
		this.restCuisineType = restCuisineType;
		this.restRatings = restRatings;
		this.restDeliveryTime = restDeliveryTime;
		this.restImageUrl= restImageUrl;
		this.restIsAvaialable = restIsAvaialable;
	}

	
	
	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public String getRestName() {
		return restName;
	}

	public void setRestName(String restName) {
		this.restName = restName;
	}

	public int getRestAdminId() {
		return restAdminId;
	}

	public void setRestAdminId(int restAdminId) {
		this.restAdminId = restAdminId;
	}

	public String getRestAddress() {
		return restAddress;
	}

	public void setRestAddress(String restAddress) {
		this.restAddress = restAddress;
	}

	public String getRestCuisineType() {
		return restCuisineType;
	}

	public void setRestCuisineType(String restCuisineType) {
		this.restCuisineType = restCuisineType;
	}

	public String getRestRatings() {
		return restRatings;
	}

	public void setRestRatings(String restRatings) {
		this.restRatings = restRatings;
	}

	public String getRestDeliveryTime() {
		return restDeliveryTime;
	}

	public void setRestDeliveryTime(String restDeliveryTime) {
		this.restDeliveryTime = restDeliveryTime;
	}

	public String getRestImageUrl() {
		return restImageUrl;
	}

	public void setRestImageUrl(String restImageUrl) {
		this.restImageUrl = restImageUrl;
	}

	public String getRestIsAvaialable() {
		return restIsAvaialable;
	}

	public void setRestIsAvaialable(String restIsAvaialable) {
		this.restIsAvaialable = restIsAvaialable;
	}

	@Override
	public String toString() {
		return "Restaurant [restaurantId=" + restaurantId + ", restName=" + restName + ", restAdminId=" + restAdminId
				+ ", restAddress=" + restAddress + ", restCuisineType=" + restCuisineType + ", restRatings="
				+ restRatings + ", restDeliveryTime=" + restDeliveryTime + ", restImageUrl=" + restImageUrl
				+ ", restIsAvaialable=" + restIsAvaialable + "]";
	}


	public String getRestDeliveryTime1() {
		// TODO Auto-generated method stub
		return null;
	}


	
	
	
}
