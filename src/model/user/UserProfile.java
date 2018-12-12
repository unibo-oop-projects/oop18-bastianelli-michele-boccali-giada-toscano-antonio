package model.user;

import java.io.Serializable;

public class UserProfile implements Serializable {

    private static final transient long serialVersionUID = 7059418592537089664L;

    private static final String USERNAME = "Username: ";
    private static final String PASSWORD = "Password: ";

    private String username;
    private String password;

    public UserProfile(final String username, final String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(final String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(final String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return usernameToString() + ", " + PASSWORD + password + "; ";
    }

    public String usernameToString() {
        return USERNAME + username;
    }
}
