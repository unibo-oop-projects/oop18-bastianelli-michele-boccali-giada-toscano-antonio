package test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.Before;
import org.junit.Test;

import enumerators.Level;
import enumerators.PlayerCharacter;
import model.user.CurrentUser;
import model.user.User;
import model.user.UserProfile;
import utils.FileUserManager;

/**
 *
 */
public class UserTest {

    private UserProfile userProfile;
    private Set<User> set;

    /**
     * Creation of an user profile.
     */
    @Before
    public void init() {
        userProfile = new UserProfile("Admin", "1234");
        CurrentUser.getInstance().setUser(new User(userProfile));
        set = new HashSet<>();
        set.add(new User(userProfile));
    }

    /**
     * 
     */
    @Test
    public void testCurrentUserCreation() {
        assertNotNull("User not initializate", CurrentUser.getInstance().getUser());
        assertTrue("Username don't match", CurrentUser.getInstance().getUser().getUserProfile().getUsername().equals(userProfile.getUsername()));
        assertTrue("Password don't match", CurrentUser.getInstance().getUser().getUserProfile().getPassword().equals(userProfile.getPassword()));
        assertSame("Wrong init height", CurrentUser.getInstance().getUser().getMaxHeight(), 0);
        CurrentUser.getInstance().setNextCurrentLevel();
        assertTrue("Wrong init Level", CurrentUser.getInstance().getUser().getLevel().equals(Level.LEVEL_1));
        assertTrue("Wrong init character", CurrentUser.getInstance().getUser().getCurrentCharacter().equals(PlayerCharacter.values()[0]));
    }

    /**
     * 
     */
    @Test
    public void testSearching() {
        assertTrue("Username not present", FileUserManager.searchUsername(set, userProfile.getUsername()).isPresent());
        assertTrue("UserProfile not present", FileUserManager.searchUserProfile(set, userProfile).isPresent());
    }

}
