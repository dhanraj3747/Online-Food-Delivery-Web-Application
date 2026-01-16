package com.tap.Servlets;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/checklogin")
public class Checklogin  extends HttpServlet{

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		HttpSession session= req.getSession(false);
		
		String redirectpage= req.getParameter("redirect");
		
		if(session ==null || session.getAttribute("user") == null)
		{		//user not log in
			
		req.getSession().setAttribute("redirectafterlogin", redirectpage);
		
		resp.sendRedirect("log.html");
		}
		else
		{
			//user already login
			
			resp.sendRedirect(redirectpage);
		}
		
	}
}
