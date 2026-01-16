package com.tap.model;

public class Menu {

	
	
	private int menuId;
	private int restaurantId;
	private String menuName;
	private String menuDesc;
	private Double  menuPrice;
	private String menuRatings;
	private String menuImageUrl;
	private String menuIsAvaialable;

	
	public Menu(int restaurant_id, int restaurant_id2, String menu_name, String menu_desc, String menu_price, String menu_ratings, String menu_image_url, String menu_is_avaialable) {
		// TODO Auto-generated constructor stub
	}


	public Menu(int menuId, int restaurantId, String menuName, String menuDesc, Double  menuPrice, String menuRatings,
			String menuImageUrl, String menuIsAvaialable) {
		super();
		this.menuId = menuId;
		this.restaurantId = restaurantId;
		this.menuName = menuName;
		this.menuDesc = menuDesc;
		this.menuPrice = menuPrice;
		this.menuRatings = menuRatings;
		this.menuImageUrl = menuImageUrl;
		this.menuIsAvaialable = menuIsAvaialable;
	}


	
	
	

	public Menu(int restaurantId, String menuName, String menuDesc, Double menuprice, String menuRatings,
			String menuImageUrl, String menuIsAvaialable) {
		super();
		this.restaurantId = restaurantId;
		this.menuName = menuName;
		this.menuDesc = menuDesc;
		this.menuPrice = menuprice;
		this.menuRatings = menuRatings;
		this.menuImageUrl = menuImageUrl;
		this.menuIsAvaialable = menuIsAvaialable;
	}




	public int getMenuId() {
		return menuId;
	}


	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}


	public int getRestaurantId() {
		return restaurantId;
	}


	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}


	public String getMenuName() {
		return menuName;
	}


	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}


	public String getMenuDesc() {
		return menuDesc;
	}


	public void setMenuDesc(String menuDesc) {
		this.menuDesc = menuDesc;
	}


	public Double getMenuPrice() {
		return menuPrice;
	}


	public void setMenuPrice(Double  menuPrice) {
		this.menuPrice = menuPrice;
	}


	public String getMenuRatings() {
		return menuRatings;
	}


	public void setMenuRatings(String menuRatings) {
		this.menuRatings = menuRatings;
	}


	public String getMenuImageUrl() {
		return menuImageUrl;
	}


	public void setMenuImageUrl(String menuImageUrl) {
		this.menuImageUrl = menuImageUrl;
	}


	public String getMenuIsAvaialable() {
		return menuIsAvaialable;
	}


	public void setMenuIsAvaialable(String menuIsAvaialable) {
		this.menuIsAvaialable = menuIsAvaialable;
	}


	@Override
	public String toString() {
		return "Menu [menuId=" + menuId + ", restaurantId=" + restaurantId + ", menuName=" + menuName + ", menuDesc="
				+ menuDesc + ", menuPrice=" + menuPrice + ", menuRatings=" + menuRatings + ", menuImageUrl="
				+ menuImageUrl + ", menuIsAvaialable=" + menuIsAvaialable + "]";
	}

	
	
}
