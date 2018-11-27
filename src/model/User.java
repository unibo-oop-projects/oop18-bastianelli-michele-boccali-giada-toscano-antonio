package model;

import java.io.Serializable;

public final class User implements Serializable {

	private static transient final long serialVersionUID = 1189272148450093523L;
	
	private static transient User instance = new User();
	private UserData userData;
	private UserProfile userProfile;
	
	private User() {}

	public static User getInstance() {
		return instance;
	}
	
	public UserData getUserData() {
		return userData;
	}
	
	public void setUserData(UserData userData) {
		this.userData = userData;
	}
	
	public UserProfile getUserProfile() {
		return userProfile;
	}
	
	public void setUserProfile(UserProfile userProfile) {
		this.userProfile = userProfile;
	}
	
	public void setUser(UserProfile userProfile, UserData userData) {
		this.setUserProfile(userProfile);
		this.setUserData(userData);
	}

	@Override
	public String toString() {
		return userProfile.toString() + userData.toString() + ";";
	}
}
