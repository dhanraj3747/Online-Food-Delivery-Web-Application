package com.tap.Servlets;

import java.io.IOException;


import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoimplme.Menudaoimpl;
import com.tap.model.Menu;


@WebServlet("/menu")
public class MenuServlets extends HttpServlet{
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
	
		
		
		Menudaoimpl menudaoimpl = new Menudaoimpl();
		
		//take the data from url
		List<Menu> allMenusByRestaurantId = menudaoimpl.getAllMenusByRestaurantId(restaurantId);
		for (Menu menu : allMenusByRestaurantId) {
			
			System.out.println(menu);
		}
		
		req.setAttribute("allMenusByRestaurantId" ,allMenusByRestaurantId );
		
		
		RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
		
		
	}
		
	}


