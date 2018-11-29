package model;

/**
 * User currently connected in the application.
 * This class is singleton
 */

public final class CurrentUser {

	private static CurrentUser instance = new CurrentUser();
	private User user;
	
	private CurrentUser() {}
	
	public static CurrentUser getInstance() {
		return instance;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
