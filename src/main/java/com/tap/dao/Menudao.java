package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;



public interface Menudao {
	
	
	
	    int addMenu(Menu menu);

	    Menu getMenuById(int menuId);

	    int updateMenu(String menuisavaialable, int menuId);

	    int deleteMenu(int menuId);

	    List<Menu> getAllMenus();

		List<Menu> getAllMenusByRestaurantId(int restaurantid);
	

}
