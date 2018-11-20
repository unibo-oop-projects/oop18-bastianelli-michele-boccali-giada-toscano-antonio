package view;

import com.google.common.eventbus.EventBus;

import common.MsgEvent;
import common.MsgStrings;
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

public class LoginView extends EventBusConnection implements View {
	
	private BorderPane borderPane = new BorderPane();
	private AnchorPane anchorPane;
	private Scene scene;
	private TextField usernameField;
	private PasswordField passwordField;
	private Label error;
	
	
	public LoginView(EventBus bus) {
		super(bus);
		anchorPane = new AnchorPane();
		this.scene = new Scene(anchorPane);
		anchorPane.getChildren().add(borderPane);
		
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
		//TODO generare evento
		loginBtn.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.LOGIN, this.getClass().getName())));
		Button newProfileBtn = new Button("New Profile");
		//TODO generare evento
		newProfileBtn.setOnAction(e -> getBus().post(new MsgEvent(MsgStrings.REGISTER, this.getClass().getName())));
		
		buttonBox.getChildren().addAll(loginBtn, newProfileBtn);
		borderPane.setBottom(buttonBox);
	}

	private Label createLabel(String name){
		Label l = new Label(name);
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
