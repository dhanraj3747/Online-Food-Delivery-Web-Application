package com.tap.Servlets;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoimplme.UserDaoImpl;
import com.tap.model.User;




public class RegisterServlets extends HttpServlet {
	
 
     @Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		 
		 
		String username  =   req.getParameter("username");
		String email  =   req.getParameter("email");
		String password =   req.getParameter("password");
		String phone   =    req.getParameter("phone");
		String address  =   req.getParameter("address");
		String role  =   req.getParameter("role");
	
		UserDaoImpl udaoI =   new UserDaoImpl();
		
		
		  User user =  new User(username,email,password,phone,address,role);
		  
		  
		  
		  
		  int zo = udaoI.addUser(user);
		  
		  
		  if(zo==1)
		  {
			  resp.sendRedirect("restaurant");
		  }
		  
		 
		 
		  
		 
		  
		  
		  
		  
		  
		  
	 }
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
	 
}
