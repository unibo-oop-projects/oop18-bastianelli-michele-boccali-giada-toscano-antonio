package view;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import controller.EventBusConnection;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

public class LoginView extends EventBusConnection implements View {
	
	private BorderPane borderPane = new BorderPane();
	private Scene scene;
	private AnchorPane anchorPane;

	private TextField usernameField;
	private PasswordField passwordField;
	private Label error;
	
	public LoginView(EventBus bus) {
		super(bus);
		anchorPane = new AnchorPane();
		scene = new Scene(anchorPane);
		anchorPane.getChildren().add(borderPane);
		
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
		//TODO generare evento
		loginBtn.setOnAction(e -> getBus().post(new MsgEvent("", this.getClass().getName())));
		Button newProfileBtn = new Button("New Profile");
		//TODO generare evento
		newProfileBtn.setOnAction(e -> {});
		
		buttonBox.getChildren().addAll(loginBtn, newProfileBtn);
		borderPane.setBottom(buttonBox);
	}

	private Label createLabel(String name){
		Label l = new Label(name);
		l.setFont(new Font(20));
		return l;
	}
	
	@Override
	public Scene getScene() {
		return this.scene;
	}
	
	public String getUsername() {
		return usernameField.getText();
	}

	public String getPassword() {
		return passwordField.getText();
	}

	public void setErrorMsg(String errorMsg) {
		error.setText(errorMsg);
		error.setVisible(true);
	}
}
