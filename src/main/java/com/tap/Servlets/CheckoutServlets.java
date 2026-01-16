package com.tap.Servlets;

import java.io.IOException;

import java.sql.Timestamp;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.tap.daoimplme.Orderitemdaoimpl;
import com.tap.daoimplme.OrdersDaoImpl;
import com.tap.model.Cart;
import com.tap.model.Cartitem;
import com.tap.model.Orderitem;
import com.tap.model.Orders;
import com.tap.model.User;


@SuppressWarnings("serial")
@WebServlet("/checkout")
public class CheckoutServlets  extends HttpServlet{ 

	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		 HttpSession session = req.getSession();
		 Cart cart  = (Cart) session.getAttribute("cart");
		 
		 User user= (User) session.getAttribute("user"); 
		 
		 int restaurantId=(Integer)session.getAttribute("oldrestaurantId");
		 
		 
		 String address  = req.getParameter("address");
		 
		 String paymentmode = req.getParameter("paymentMode");
		 
		 if(user==null)
		 {
			 req.getRequestDispatcher("login.html").forward(req, resp);
		 }
		
		if(cart!=null  && user!= null  && !cart.getItems().isEmpty()) 
		{
			
			Orders  orders = new Orders();
			
			orders.setUserId(user.getUserId());
			orders.setRestaurantId(restaurantId);
			orders.setOrderDate(new Timestamp(System.currentTimeMillis()));
			orders.setOrderAddress(address);
			orders.setOrderStatus("Pending");
			orders.setOrderPaymentMode(paymentmode);
			
			
			double totalAmount=0.000;
			
			for(Cartitem  item: cart.getItems().values()) {
				
				 totalAmount = totalAmount+ item.getQuantity()*item.getPrice();
			}
			
			
			orders.setOrderTotalAmount(totalAmount);
			
			
			
			OrdersDaoImpl ordersDaoImpl = new OrdersDaoImpl ();
			
			
			int orderId = ordersDaoImpl.addOrder(orders);
			
			
			
			for(Cartitem  item: cart.getItems().values()) {
				
			  int itemId=item.getItemId();
			  int quantity=item.getQuantity();
			  String name=item.getName();
			  double totalPrice= item.getTotalPrice();
			  
			  
			  Orderitem orderitem = new Orderitem();
			  
			  
			  orderitem.setOrderId(orderId);
			  
			  orderitem.setOrderitemQuantity(quantity);
			  
			  orderitem.setOrderitemName(name);
			  
			  orderitem.setOrderitemTotalPrice(totalPrice);
			  
			   Orderitemdaoimpl orderItemDaoImpl= new Orderitemdaoimpl();
			   orderItemDaoImpl.addOrderItem(orderitem);
			  
			
			
			
			
			
			session.removeAttribute("cart");
			session.removeAttribute("oldrestaurantId");
			
			resp.sendRedirect("foodrestaurant.jsp");
			}
			
		}
		else
		{
			resp.sendRedirect("cart1.jsp");
		}
		
		
		
	}
	}
	

