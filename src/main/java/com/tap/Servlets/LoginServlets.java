package com.tap.Servlets;

import java.io.IOException;



import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.tap.daoimplme.UserDaoImpl;
import com.tap.model.User;


@WebServlet("/login")
public class LoginServlets extends HttpServlet {
	
	
	
	
	String user=null;
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
	
			
			String email  = req.getParameter("email");
			String password = req.getParameter("password");
			
			UserDaoImpl udaoI =   new UserDaoImpl();
			
			
			 
			  
			   User u  =  udaoI.getUserById(email);
			 
	
				 
			    if(u != null ) {
			    	 
		
			      if(password .equals(u.getPassword()))
			   		{
			   			resp.sendRedirect("restaurant");
			   		}
			   		else {
			   			resp.sendRedirect("Newregister.html");
			   		}
			   		
			    }
			    else
			    {
			    	resp.sendRedirect("Newregister.html");
			    }
			  
			  
				
	}
			
			
}


   


