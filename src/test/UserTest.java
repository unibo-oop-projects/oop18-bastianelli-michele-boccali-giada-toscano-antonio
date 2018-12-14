package test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.Test;

import controller.FileUserManager;
import controller.menu.LoginMenu;
import enumerators.Level;
import enumerators.PlayerCharacter;
import model.user.CurrentUser;
import model.user.User;
import model.user.UserProfile;

/**
 *
 */
public class UserTest {

    /**
     * 
     */
    @Test
    public void testCurrentUserCreation() {
        final UserProfile userProfile = new UserProfile("Admin", "1234");
        CurrentUser.getInstance().setUser(new User(userProfile));
        assertNotNull("User not initializate", CurrentUser.getInstance().getUser());
        assertTrue("Username don't match", CurrentUser.getInstance().getUser().getUserProfile().getUsername().equals(userProfile.getUsername()));
        assertTrue("Password don't match", CurrentUser.getInstance().getUser().getUserProfile().getPassword().equals(userProfile.getPassword()));
        CurrentUser.getInstance().setNextCurrentLevel();

        assertTrue("Wrong init height", CurrentUser.getInstance().getUser().getMaxHeight() == 0);
        assertTrue("Wrong init Level", CurrentUser.getInstance().getUser().getLevel().equals(Level.LEVEL_1));
        assertTrue("Wrong init character", CurrentUser.getInstance().getUser().getCurrentCharacter().equals(PlayerCharacter.values()[0]));
        
    }

    /**
     * 
     */
    @Test
    public void testSearchingProfile() {
        final UserProfile userProfile = new UserProfile("Admin", "1234");
        final Set<User> set = new HashSet<>();
        set.add(new User(userProfile));
        assertTrue("Username not present", FileUserManager.searchUsername(set, userProfile.getUsername()).isPresent());
        assertTrue("UserProfile not present", FileUserManager.searchUserProfile(set, userProfile).isPresent());
    }
}
