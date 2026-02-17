package com.subham.bookmark;

import com.subham.bookmark.entities.Bookmark;
import com.subham.bookmark.entities.User;
import com.subham.bookmark.managers.BookmarkManager;
import com.subham.bookmark.managers.UserManager;

public class Launch {
	private static User[] users;
	private static Bookmark[][] bookmarks;

	private static void loadData() {
		System.out.println("1. Loading data...");
		DataStore.loadData();

		users = UserManager.getInstance().getUsers();
		bookmarks = BookmarkManager.getInstance().getBookmarks();

//		System.out.println("2. Printing Data...");
//		printUserData();
//		printBookmarkData();
	}

//	private static void printUserData() {
//		for (User user : users) {
//			System.out.println(user);
//		}
//	}
//
//	private static void printBookmarkData() {
//		for (Bookmark[] bookmarkList : bookmarks) {
//			for (Bookmark bookmark : bookmarkList) {
//				System.out.println(bookmark);
//			}
//		}
//	}

	private static void start() {
//		System.out.println("\n3. Bookmarking...");
		for (User user : users) {
			View.browse(user, bookmarks);
		}
	}

	public static void main(String[] args) {
		loadData();
		start();
	}
}
