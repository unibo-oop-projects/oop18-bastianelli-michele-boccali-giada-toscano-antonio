package controller.menu;

import java.util.Set;

import javax.crypto.Cipher;

import common.CommonStrings;
import common.EventBusConnection;
import common.MsgStrings;
import common.events.MsgEvent;
import common.events.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.CurrentUser;
import model.User;
import model.UserData;
import model.UserProfile;
import utils.CryptDecryptString;
import utils.FileManagerImpl;
import view.menu.LoginView;

/**
 * The login menu controller class. This class create the LoginView and manage MsgEvent.
 */
public class LoginMenu extends EventBusConnection implements Controller {

	private final LoginView view;
	
	public LoginMenu() {
		super();
		this.view = new LoginView(this);
	}

	@Override
	public void sendMsgEvent(final MsgEvent event) {
		final String msg = event.getMsg();
		
		switch (msg) {
			case MsgStrings.LOGIN:
				if(login()) {
					getBus().post(new SceneEvent(SceneType.MENU));
					getBus().unregister(this);
				}
				break;
			case MsgStrings.REGISTER:
				if(newProfile()) {
					getBus().post(new SceneEvent(SceneType.MENU));
					getBus().unregister(this);
				}
				break;
			default:
				break;
		}
	}

	@Override
	public Scene getScene() {
		return this.view.getScene();
	}
	
	/**
	 * Create a UserProfile with the credential given by input.
	 * The password is crypted.
	 * @return The UserProfile created.
	 */
	private UserProfile getInputFromView() {
		final String key = CommonStrings.KEY;
		final String pass = CryptDecryptString.execCryptDecrypt(Cipher.ENCRYPT_MODE, key, view.getPassword());
		return new UserProfile(view.getUsername(), pass);
	}
	
	/**
	 * Check if fields in LoginView are filled
	 * @return true if username and password are present
	 */
	private boolean isInputPresent() {
		return ((view.getUsername().isEmpty() || view.getPassword().isEmpty()) ? false : true);
	}
	
	/**
	 * Search if the username is present in the given set of User
	 * @param set : the set of already existing User
	 * @param username : username to be search
	 * @return true if the username is already present
	 */
	private boolean searchUsername(final Set<User> set, final String username) {
		for (final User user : set) {
			if(user.getUserProfile().getUsername().equals(username)) {
				return true;
			}
		}
		return false;
	}
	
	/**
	 * Search if a profile is present in the given set of User
	 * @param set : the set of already existing User
	 * @param profile : profile to be search
	 * @return true if username and password match
	 */
	private boolean searchUserProfile(final Set<User> set, final UserProfile profile) {
		for (final User user : set) {
			if(user.getUserProfile().getUsername().equals(profile.getUsername()) && 
				(user.getUserProfile().getPassword().equals(profile.getPassword()))) {
					CurrentUser.getInstance().setUser(new User(user.getUserProfile(), user.getUserData()));
					return true;
			}
		}
		return false;
	}
	
	
	private boolean login() {
		if(isInputPresent()) {
			final UserProfile user = getInputFromView();
			final FileManagerImpl<User> fm = new FileManagerImpl<User>();
			final Set<User> s = fm.load(CommonStrings.LOGIN_FILE);
			if(!s.isEmpty()) {
				if(searchUserProfile(s, user)) {
					return true;
				}
				else {
					view.setErrorMsg("Wrong username and/or password");
				}
			}
			else {
				view.setErrorMsg("Create a profile before login!");
			}
		}
		else {
			view.setErrorMsg("Username and Password can't be empty");
		}
		return false;
	}
	
	private boolean newProfile() {
		if(isInputPresent()) {
			final UserProfile profile = getInputFromView();
			final FileManagerImpl<User> fm = new FileManagerImpl<User>();
			final Set<User> s = fm.load(CommonStrings.LOGIN_FILE);
			
			if(s.isEmpty() || !searchUsername(s, profile.getUsername())) {
				CurrentUser.getInstance().setUser(new User(profile, new UserData()));				
				s.add(CurrentUser.getInstance().getUser());
				fm.save(CommonStrings.LOGIN_FILE, s);
				return true;
			}
			else if(searchUsername(s, profile.getUsername())) {
					view.setErrorMsg("Profile already exist!");
			}
		}
		else {
			view.setErrorMsg("Username and Password can't be empty");
		}
		return false;
	}
	
}
