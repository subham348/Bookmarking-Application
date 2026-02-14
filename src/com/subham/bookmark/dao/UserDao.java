package com.subham.bookmark.dao;

import com.subham.bookmark.DataStore;
import com.subham.bookmark.entities.User;

public class UserDao {
	public User[] getUsers() {
		return DataStore.getUsers();
	}
}
