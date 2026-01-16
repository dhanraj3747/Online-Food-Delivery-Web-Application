package com.tap.daoimplme;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Restaurantdao;
import com.tap.model.Restaurant;
import com.tap.utility.DBconnection;

	public  class Restaurantdaoimpl implements Restaurantdao {

// 🔹 SQL Queries
	    public static final String INSERT_RESTAURANT ="insert into `restaurants`"
	    		+ "(  restname, restadminid, restaddress, restcuisinetype, restratings, "
	        + "restdeliverytime, restimageurl,restisavaialable) values (?,?,?,?,?,?,?,?)";

	    public static final String GET_RESTAURANT_BY_ID ="select * from restaurants where restaurantId=?";

	    public static final String UPDATE_RESTAURANT_BY_ID =  "update restaurants set restIsAvaialable=? where restaurantId=?";

	    public static final String DELETE_RESTAURANT_BY_ID = "delete from restaurants where restaurantId=?";

	    public static final String GET_ALL_RESTAURANTS = "select * from restaurants";
	    

           public Restaurantdaoimpl() {
   			// TODO Auto-generated constructor stub
		}

		// 🔹 Add Restaurant
	    @Override
	    public int addRestaurant(Restaurant restaurant) {
	        int x = 0;

	        try (Connection con = DBconnection.getconnection();
	             PreparedStatement pstmt = con.prepareStatement(INSERT_RESTAURANT)) {

	          
	            pstmt.setString(1, restaurant.getRestName());
	            pstmt.setInt(2, restaurant.getRestAdminId());
	            pstmt.setString(3, restaurant.getRestAddress());
	            pstmt.setString(4, restaurant.getRestCuisineType());
	            pstmt.setString(5, restaurant.getRestRatings());
	            pstmt.setString(6, restaurant.getRestDeliveryTime());
	            pstmt.setString(7, restaurant.getRestImageUrl());

	            pstmt.setString(8, restaurant.getRestIsAvaialable());

	            x = pstmt.executeUpdate();
	            
	            
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return x;
	    }

	  

		// 🔹 Get Restaurant By ID
	    @Override
	    public Restaurant getRestaurantById(int restaurantId) {

	        Restaurant restaurant = null;

	        try (Connection con = DBconnection.getconnection();
	             PreparedStatement pstmt = con.prepareStatement(GET_RESTAURANT_BY_ID)) {

	            pstmt.setInt(1, restaurantId);
	            ResultSet res = pstmt.executeQuery();
	            
	            while(res.next()) {

	            int restaurant_id = res.getInt("restaurantid");
	            String rest_name = res.getString("restname");
	            int rest_admin_id = res.getInt("restadminid");
	            String rest_address = res.getString("restaddress");
	            String rest_cuisine_type = res.getString("restcuisinetype"); 
	            String rest_ratings = res.getString("restratings");
	            String restdeliverytime = res.getString("restdeliverytime");
	            String rest_image_url = res.getString("restimageurl");
	           String  rest_is_available = res.getString("restisavaialable");

	             restaurant = new Restaurant(
	                    restaurant_id,
	                    rest_name, 
	                    rest_admin_id,
	                    rest_address,
	                    rest_cuisine_type,
	                    rest_ratings,
	                    restdeliverytime,
	                    rest_image_url,
	                    rest_is_available );

	               
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        
	       
			return restaurant;
	    }

	    // 🔹 Update Restaurant Availability
	    @Override
	    public int updateRestaurant(String active, int restaurantId) {
	        int x = 0;

	        try (Connection con = DBconnection.getconnection();
	             PreparedStatement pstmt = con.prepareStatement(UPDATE_RESTAURANT_BY_ID)) {

	            pstmt.setString(1, active);
	            pstmt.setInt(2, restaurantId);

	            x = pstmt.executeUpdate();
	            
	        } 
	        
	        catch (Exception e)
	        {
	            e.printStackTrace();
	        }
	        
	        return x;
	    }

	    // 🔹 Delete Restaurant
	    @Override
	    public int deleteRestaurant(int restaurantId) {
	        int x = 0;

	        try (Connection con = DBconnection.getconnection();
	             PreparedStatement pstmt = con.prepareStatement(DELETE_RESTAURANT_BY_ID)) {

	            pstmt.setInt(1, restaurantId);
	            
	            x = pstmt.executeUpdate();
	            
	        }
	        catch (Exception e)
{
	            e.printStackTrace();
	        }
	        return x;
	    }

	    // 🔹 Get All Restaurants
	    @Override
	    public List<Restaurant> getAllRestaurants() {

	        List<Restaurant> list = new ArrayList<>();

	        try (Connection con = DBconnection.getconnection();
	             Statement stmt = con.createStatement()) {

	            ResultSet res = stmt.executeQuery(GET_ALL_RESTAURANTS);

	            while (res.next()) {
	                Restaurant r = new Restaurant(
	                        res.getInt("restaurantId"),
	                        res.getString("restName"),
	                        res.getInt("restAdminId"),
	                        res.getString("restAddress"),
	                        res.getString("restCuisineType"),
	                        res.getString("restRatings"),
	                        res.getString("restDeliveryTime"),
	                        res.getString("restImageUrl"),
	                        res.getString("restIsAvaialable"));
	                
	                list.add(r);
	            }
	            
	        } 
	        catch (Exception e) {
	            e.printStackTrace();
	        }
	        
	        return list;
	    }

	

}
