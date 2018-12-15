package model.user;

import java.io.Serializable;

/**
 * User profile information to login. It contains username and password.
 */
public class UserProfile implements Serializable {

    private static final transient long serialVersionUID = 7059418592537089664L;

    private static final String USERNAME = "Username: ";
    private static final String PASSWORD = "Password: ";

    private String username;
    private String password;

    /**
     * Contructor with user profile information.
     * @param username : the username
     * @param password : the password
     */
    public UserProfile(final String username, final String password) {
        this.username = username;
        this.password = password;
    }

    /**
     * Get user's username.
     * @return user's username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Set user's username.
     * @param username : user's username
     */
    public void setUsername(final String username) {
        this.username = username;
    }

    /**
     * Get user's password.
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Set user's password.
     * @param password : the password
     */
    public void setPassword(final String password) {
        this.password = password;
    }

    @Override
    public final String toString() {
        return usernameToString() + ", " + passwordToString() + "; ";
    }

    /**
     * username's to string.
     * @return username's to string
     */
    public String usernameToString() {
        return USERNAME + username;
    }

    /**
     * password's to string.
     * @return username's to string
     */
    public String passwordToString() {
        return PASSWORD + password;
    }
}
