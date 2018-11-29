package view.menu;

import common.MsgStrings;
import common.events.MsgEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import view.GenericView;

public class LoginView extends GenericView {
	
	private TextField usernameField;
	private PasswordField passwordField;
	private Label error;
	
	
	public LoginView() {
		super();
		BorderPane borderPane = new BorderPane();
		super.init(borderPane);
		
		//title
		Label title = new Label("Jump Mania");
		borderPane.setTop(title);
		
		//central
		VBox textBox = new VBox();
		
		Label username = createLabel("Username");
		usernameField = new TextField();
		
		Label password = createLabel("Password");
		passwordField = new PasswordField();
		
		error = new Label();
		error.setVisible(false);
		
		textBox.getChildren().addAll(username, usernameField, password, passwordField, error);
		borderPane.setCenter(textBox);
		
		//bottom
		HBox buttonBox = new HBox();
		
		Button loginBtn = new Button("Login");
		loginBtn.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.LOGIN, this.getClass().getName())));
		Button newProfileBtn = new Button("New Profile");
		newProfileBtn.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.REGISTER, this.getClass().getName())));
		
		buttonBox.getChildren().addAll(loginBtn, newProfileBtn);
		borderPane.setBottom(buttonBox);
	}

	private Label createLabel(String name){
		Label l = new Label(name);
		return l;
	}
	
	/**
	 * Returns the given input username
	 * @return the username
	 */
	public String getUsername() {
		return usernameField.getText();
	}

	/**
	 * Returns the given input password
	 * @return the password
	 */
	public String getPassword() {
		return passwordField.getText();
	}

	/**
	 * Set the error message and set it visible
	 * @param errorMsg : String with the error message
	 */
	public void setErrorMsg(String errorMsg) {
		error.setText(errorMsg);
		error.setVisible(true);
	}
}
