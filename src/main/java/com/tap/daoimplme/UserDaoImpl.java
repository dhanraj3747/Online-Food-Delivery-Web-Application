package com.tap.daoimplme;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Userdao;
import com.tap.model.User;
import com.tap.utility.DBconnection;


public class UserDaoImpl implements Userdao{

	 public static final  String INSERT_USER ="insert "
+ "into `user`(username,email,password,phone,address,role,createdDate,lastLoginDate) "
+ "values (?,?,?,?,?,?,?,?)";
	 
	 public static final String GET_USER_BY_EMAIL_ID ="select * from `user` where email=?";

	 public static final String UPDATE_USER_BY_ID="update `user` set  password=? where userId=?";
	 
	 public static final String DELETE_USER_BY_ID="delete from `user`  where userId=?";
	 
	 public static final String GET_ALL_USER="select * from `user`";
	 
	
	public static 	 PreparedStatement pstmt;

	@Override
	public int addUser(User user) {
    
      int x = 0;
	 
	 try(Connection con = DBconnection.getconnection();
			
		 PreparedStatement pstmt = con.prepareStatement(INSERT_USER);)
	 
	 {
		
		 
		 pstmt.setString(1,user.getUsername());
		 pstmt.setString(2, user.getEmail());
		 pstmt.setString(3, user.getPassword());
		 pstmt.setString(4, user.getPhone());
		 pstmt.setString(5, user.getAddress());
		 pstmt.setString(6,  user.getRole());
		 pstmt.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
		 pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
		
		  x = pstmt.executeUpdate();
		  
		  }
	 catch(Exception e)
	 {
		 e.printStackTrace();
	 }
	 
	 return x;
	 
		
	}

	@Override
	public User getUserById(String  email) {
		
		User user=null;
		
		try(Connection con  = DBconnection.getconnection();	
			 PreparedStatement   pstmt  = con.prepareStatement(GET_USER_BY_EMAIL_ID );
				)
		{
			
			
			
			
			
			
			
			
			
			 
			 pstmt.setString(1, email);
			
			 ResultSet res = pstmt.executeQuery();
			
			 
			 if(res.next())
			 {
				 
							 int userid = res.getInt("userId");
							 String uname = res.getString("username");
							 String uemail = res.getString("email");
							 String upassword =	 res.getString("password");
					     	String  uphone 	= res.getString("phone");
							String uaddress  = res.getString("address");
							String urole = res.getString("role");
							Timestamp ucreateddate =  res.getTimestamp("createdDate");
							Timestamp ulastlogin=  res.getTimestamp("lastLoginDate");
							 
			  
				user= 	new User(userid, uname, uemail, upassword, uphone, uaddress, urole, ucreateddate, ulastlogin);
				
			 }
			
			
		}
		
		catch(Exception e)
		{
		  e.printStackTrace();
		}
	
		return user;
	}

	@Override
	public int updateUser(String password, int userId) {
		int x= 0;
		try(Connection con= DBconnection.getconnection();
		
	     PreparedStatement pstmt = con.prepareStatement(UPDATE_USER_BY_ID);)
		{
			pstmt.setString(1,password);
			pstmt.setInt(2,userId);
			
			x  = pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return x;
		
		
	}

	@Override
	public int deleteUser(int userId) {
		
		
		int x =0;
		try(Connection con = DBconnection.getconnection();
		
		PreparedStatement pstmt  = con.prepareStatement(DELETE_USER_BY_ID);)
		{
			pstmt.setInt(1, userId);
			
			x  = pstmt.executeUpdate();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return x;
	}

	@Override
	public List<User> getAllUsers() {
		
	List <User> list= new ArrayList<User>();
		
		try(Connection con = DBconnection.getconnection();
		
		Statement stmt = con.createStatement();)
		
		{
			ResultSet res = stmt.executeQuery(GET_ALL_USER);
			
			while(res.next())
			{
				int id = res.getInt("userId");
				String uname= res.getString("username");
				String uemail=res.getString("email");
				String upass=res.getString("password");
				String uphone= res.getString("address");
				String urole= res.getString("role");
				Timestamp ucreate = res.getTimestamp("createdDate");
				Timestamp ulast=res.getTimestamp("lastLoginDate");
				
				
				 User user = new User(uname, uemail, upass, upass, uphone, urole,ucreate ,ulast);
				 
				 list.add(user);
			}
		}
		
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return list;

}
}
