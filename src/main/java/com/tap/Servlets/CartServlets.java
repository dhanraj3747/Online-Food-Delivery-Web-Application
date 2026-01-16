package com.tap.Servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.daoimplme.Menudaoimpl;
import com.tap.model.Cart;
import com.tap.model.Cartitem;
import com.tap.model.Menu;



@WebServlet("/cart")
public class CartServlets  extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		
		
		HttpSession session= req.getSession();
		
		
		Cart cart=(Cart)session.getAttribute("cart");
//		getting the oldrest from session
		Integer oldrestaurantId = (Integer)session.getAttribute("oldrestaurantId");
//		from menu
		
		int restaurantId=Integer.parseInt(req.getParameter("restaurantId"));
		  
		  
		  
		  if(cart== null  || oldrestaurantId != restaurantId)
		  {
			
			  
			  cart = new Cart();
			  session.setAttribute("cart", cart);
			  session.setAttribute("oldrestaurantId", restaurantId);
			  
		  }
		 
		  
		  String action = req.getParameter("action");
		  if(action.equals("add")) 
		  {
			  addItemToCart(req,cart);
		  }
		  else if(action.equals("update"))
		  {
			  updateItemOfCart(req,cart);
		  }
		  else if(action.equals("remove"))
		  {
			  removeItemFromCart(req,cart);
		  }
		  
		  
//		  session.setAttribute("cart", cart);	  
		  resp.sendRedirect("cart1.jsp");
		  
	}
	
	
	private void addItemToCart(HttpServletRequest req, Cart cart) {
		
		
		int itemId  =  Integer.parseInt(req.getParameter("itemId"));
		int quantity  =  Integer.parseInt(req.getParameter("quantity"));
		
		Menudaoimpl menudaoimpl = new Menudaoimpl();
		
		Menu menu = menudaoimpl.getMenuById(itemId);
		
		
		String itemMenuName = menu.getMenuName();
		Double  menuItemPrice = menu.getMenuPrice();
		
		
		
		Cartitem cartitem = new Cartitem(itemId,quantity, itemMenuName,menuItemPrice);
		
		cart.addItem(cartitem);
		
		

	}
	

	private void removeItemFromCart(HttpServletRequest req, Cart cart) {
		
		int itemId= Integer.parseInt(req.getParameter("itemId"));

		cart.removeItem(itemId);
		
	}
	

	private void updateItemOfCart(HttpServletRequest req, Cart cart) {
	
		int itemId= Integer.parseInt(req.getParameter("itemId"));
		
		int quantity= Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(itemId,quantity);
		
	}

	
		
	}


