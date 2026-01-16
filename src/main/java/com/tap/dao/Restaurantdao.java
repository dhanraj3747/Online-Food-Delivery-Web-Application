package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;

public interface  Restaurantdao {
	
	int addRestaurant(Restaurant restaurant);
	Restaurant getRestaurantById(int restaurantId);
	int updateRestaurant(String active, int restaurantId) ;
	int deleteRestaurant(int restaurantId);
	List<Restaurant> getAllRestaurants();

}
