package com.subham.bookmark.dao;

import com.subham.bookmark.DataStore;
import com.subham.bookmark.entities.Bookmark;
import com.subham.bookmark.entities.UserBookmark;

public class BookmarkDao {
	public Bookmark[][] getBookmarks() {
		return DataStore.getBookmarks();
	}

	public void saveUserBookmark(UserBookmark userBookmark) {
		DataStore.add(userBookmark);
	}
}
