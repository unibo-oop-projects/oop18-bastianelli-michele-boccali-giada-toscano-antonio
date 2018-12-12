package model.user;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Represent che User logic. It is composed of a UserProfile and a UserData.
 */
public final class User implements Serializable {

    private static final transient long serialVersionUID = 1189272148450093523L;

    private UserDataInterface userData;
    private UserProfile userProfile;

    /**
     * Create a User with the given values.
     * @param userProfile : an userProfile object
     * @param userData : an userData object
     */
    public User(final UserProfile userProfile, final UserDataInterface userData) {
        this.setUserProfile(userProfile);
        this.setUserData(userData);
    }

    /**
     * Get the UserData of the user.
     * @return the userData
     */
    public UserDataInterface getUserData() {
        return userData;
    }

    /**
     * Set the UserData of the user.
     * @param userData : the userData
     */
    public void setUserData(final UserDataInterface userData) {
        this.userData = userData;
    }

    /**
     * Get the UserProfile of the user.
     * @return the userProfile
     */
    public UserProfile getUserProfile() {
        return userProfile;
    }

    /**
     * Set the UserProfile of the user.
     * @param userProfile : the userProfile
     */
    public void setUserProfile(final UserProfile userProfile) {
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
