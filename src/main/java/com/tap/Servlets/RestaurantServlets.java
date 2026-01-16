package com.tap.Servlets;

import java.io.IOException;

import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoimplme.Restaurantdaoimpl;
import com.tap.model.Restaurant;

@SuppressWarnings("serial")
@WebServlet("/restaurant")
public class RestaurantServlets extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    System.out.println("Servlet called");

	    Restaurantdaoimpl dao = new Restaurantdaoimpl();
	    List<Restaurant> list1= dao.getAllRestaurants();
	   
	    
	    for(Restaurant restaurant1:list1)
	    {
	    	System.out.println(restaurant1);;
	    }
	    // DO NOT write to response here
//	    req.setAttribute("restaurants", list1);

    RequestDispatcher rd =
    req.getRequestDispatcher("foodrestaurant.jsp");  
    rd.forward(req, resp);

	}
}