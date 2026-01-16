package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {



private static final String URL="jdbc:mysql://localhost:3306/foodstudio";
private static final String UNAME="root";
private static final String PASS="root";
private static Connection connection;



public static Connection getconnection() {
	
	
 try {
	 
	 Class.forName("com.mysql.cj.jdbc.Driver");
	 connection = DriverManager.getConnection(URL,UNAME,PASS);
	 
 }
 catch(Exception e)
 {
	 e.printStackTrace();
 }

	
	
	return connection;
}





}
