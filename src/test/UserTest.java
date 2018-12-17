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
import model.user.CurrentUserImpl;
import model.user.UserImpl;
import model.user.UserProfile;
import model.user.UserProfileImpl;
import utils.FileUserManager;

/**
 * Check CurrentUser values.
 */
public class UserTest {

    private UserProfile userProfile;
    private Set<UserImpl> set;

    /**
     * Creation of an user profile.
     */
    @Before
    public void init() {
        userProfile = new UserProfileImpl("Admin", "1234");
        CurrentUserImpl.getInstance().setUser(new UserImpl(userProfile));
        set = new HashSet<>();
        set.add(new UserImpl(userProfile));
    }

    /**
     * Test methods of the current user.
     */
    @Test
    public void testCurrentUserCreation() {
        assertNotNull("User not initializate", CurrentUserImpl.getInstance().getUser());
        assertTrue("Username don't match", CurrentUserImpl.getInstance().getUser().getUserProfile().getUsername().equals(userProfile.getUsername()));
        assertTrue("Password don't match", CurrentUserImpl.getInstance().getUser().getUserProfile().getPassword().equals(userProfile.getPassword()));
        assertSame("Wrong init height", CurrentUserImpl.getInstance().getUser().getMaxHeight(), 0);
        CurrentUserImpl.getInstance().setNextCurrentLevel();
        assertTrue("Wrong init Level", CurrentUserImpl.getInstance().getUser().getMaxLevel().equals(Level.LEVEL_1));
        assertTrue("Wrong init character", CurrentUserImpl.getInstance().getUser().getCurrentCharacter().equals(PlayerCharacter.values()[0]));
    }

    /**
     * Test some FileUserManager methods.
     */
    @Test
    public void testSearching() {
        assertTrue("Username not present", FileUserManager.searchUsername(set, userProfile.getUsername()).isPresent());
        assertTrue("UserProfile not present", FileUserManager.searchUserProfile(set, userProfile).isPresent());
    }

}
