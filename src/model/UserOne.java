package model;

public class UserOne {

	private static UserOne instance = new UserOne();
	private User user;
	
	private UserOne() {}
	
	public static UserOne getInstance() {
		return instance;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
}
