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

	private LoginView view;
	
	public LoginMenu() {
		super();
		this.view = new LoginView();
	}

	@Override
	public void handleMsgEvent(MsgEvent event) {
		if(event.getSource().equals(view.getClass().getName())) {
			String msg = event.getMsg();
			
			switch (msg) {
				case MsgStrings.LOGIN:
					if(isInputPresent()) {
						UserProfile user = getInputFromView();
						FileManagerImpl<User> fm = new FileManagerImpl<User>();
						Set<User> s = fm.load(CommonStrings.LOGIN_FILE);
						if(!s.isEmpty()) {
							if(searchUserProfile(s, user)) {
								getBus().post(new SceneEvent(SceneType.MENU));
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
					break;
					
				case MsgStrings.REGISTER:
					if(isInputPresent()) {
						UserProfile profile = getInputFromView();
						FileManagerImpl<User> fm = new FileManagerImpl<User>();
						Set<User> s = fm.load(CommonStrings.LOGIN_FILE);
						
						if(s.isEmpty() || !searchUsername(s, profile.getUsername())) {
							CurrentUser.getInstance().setUser(new User(profile, new UserData()));				
							s.add(CurrentUser.getInstance().getUser());
							fm.save(CommonStrings.LOGIN_FILE, s);
							getBus().post(new SceneEvent(SceneType.MENU));
							getBus().unregister(view);
							getBus().unregister(this);
						}
						else if(searchUsername(s, profile.getUsername())) {
								view.setErrorMsg("Profile already exist!");
						}
					}
					else {
						view.setErrorMsg("Username and Password can't be empty");
					}
					break;
			}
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
		String pass = CryptDecryptString.execCryptDecrypt(Cipher.ENCRYPT_MODE, key, view.getPassword());
		UserProfile user = new UserProfile(view.getUsername(), pass);
		return user;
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
	private boolean searchUsername(Set<User> set, String username) {
		for (User user : set) {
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
	private boolean searchUserProfile(Set<User> set, UserProfile profile) {
		for (User user : set) {
			if(user.getUserProfile().getUsername().equals(profile.getUsername())) {
				if(user.getUserProfile().getPassword().equals(profile.getPassword())) {
					CurrentUser.getInstance().setUser(new User(user.getUserProfile(), user.getUserData()));
					return true;
				}
			}
		}
		return false;
	}
}
