package model.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class User implements Serializable {

    private static final transient long serialVersionUID = 1189272148450093523L;

    private static final String COIN = "Coin: ";
    private static final String MAX_HEIGHT = "Max Height: ";
    private static final String LEVELS = "Max level unlocked: ";
    private static final String USERNAME = "Username: ";
    private static final String CHARACTERS = "Characters unlocked: ";
    private static final String CURRENT_CHARACTERS = "Current character: ";

    private UserDataInterface userData;
    private UserProfile userProfile;

    public User(UserProfile userProfile, UserDataInterface userData) {
        this.setUserProfile(userProfile);
        this.setUserData(userData);
    }

    public UserDataInterface getUserData() {
        return userData;
    }

    public void setUserData(UserDataInterface userData) {
        this.userData = userData;
    }

    public UserProfile getUserProfile() {
        return userProfile;
    }

    public void setUserProfile(UserProfile userProfile) {
        this.userProfile = userProfile;
    }

    @Override
    public String toString() {
        return userProfile.toString() + userData.toString() + ";";
    }

    /**
     * Return a list with info and descriprion about data and profile.
     * 
     * @return a list of String
     */
    public List<String> getPublicInfo() {
        final List<String> list = new ArrayList<>();
        list.add(userProfile.usernameToString());
        list.addAll(userData.getDataList());
        return list;
    }
}
