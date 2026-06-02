package com.tap.DAO;

import java.util.List;

import com.tap.model.user;

public interface userDAO {
	
	void addUser(user user);
	
	user getUser(int userid);
	void updateuser(user user);
	void deleteuser(int userid);
	List<user> getAllusers();
	
	

}
