package controller;

import java.util.Set;

import javax.crypto.Cipher;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
import common.SceneEvent;
import enumerators.SceneType;
import javafx.scene.Scene;
import model.CryptDecryptString;
import model.FileManagerImpl;
import model.User;
import model.UserProfile;
import model.UserData;
import common.CommonStrings;
import view.LoginView;

public class LoginController extends EventBusConnection implements MsgEventHandler, Controller {

	private LoginView view;
	
	public LoginController(EventBus bus) {
		super(bus);
		this.view = new LoginView(bus);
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
						boolean insert = true;
						
						UserProfile profile = getInputFromView();
						FileManagerImpl<User> fm = new FileManagerImpl<User>();
						Set<User> s = fm.load(CommonStrings.LOGIN_FILE);
						
						if(!s.isEmpty()) {
							if(searchUsername(s, profile.getUsername())) {
								view.setErrorMsg("Profile already exist!");
								insert = false;
							}
						}
						
						if(insert) {
							User.getInstance().setUser(profile, new UserData());				
							s.add(User.getInstance());
							fm.save(CommonStrings.LOGIN_FILE, s);
						}
						getBus().post(new SceneEvent(SceneType.MENU));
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
	
	private UserProfile getInputFromView() {
		final String key = CommonStrings.KEY;
		String pass = CryptDecryptString.execCryptDecrypt(Cipher.ENCRYPT_MODE, key, view.getPassword());
		UserProfile user = new UserProfile(view.getUsername(), pass);
		return user;
	}
	
	private boolean isInputPresent() {
		return ((view.getUsername().isEmpty() || view.getPassword().isEmpty()) ? false : true);
	}
	
	private boolean searchUsername(Set<User> set, String username) {
		for (User user : set) {
			if(user.getUserProfile().getUsername().equals(username)) {
				return true;
			}
		}
		return false;
	}
	
	private boolean searchUserProfile(Set<User> set, UserProfile profile) {
		for (User user : set) {
			if(user.getUserProfile().getUsername().equals(profile.getUsername())) {
				if(user.getUserProfile().getPassword().equals(profile.getPassword())) {
					User.getInstance().setUser(user.getUserProfile(), user.getUserData());
					return true;
				}
			}
		}
		return false;
	}
}
