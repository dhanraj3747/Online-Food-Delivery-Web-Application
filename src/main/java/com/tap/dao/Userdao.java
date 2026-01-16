package com.tap.dao;

import java.util.List;

import com.tap.model.User;

public interface Userdao {

	int addUser(User user);
	User getUserById(String email);
	int  updateUser(String password,int userId);
	int  deleteUser(int userId);
	List<User>getAllUsers();
	
}
