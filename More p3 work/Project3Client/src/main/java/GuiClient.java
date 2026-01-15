import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.stage.WindowEvent;

import java.util.ArrayList;
import java.util.HashMap;

public class GuiClient extends Application {

	String username;
	TextField c1;
	Button b1;
	HashMap<String, Scene> sceneMap;
	VBox clientBox;
	Client clientConnection;
	Stage primaryStage;
	ListView<String> serverChat; // ListView for server-wide chat messages
	ListView<String> userList;   // List of active users

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		this.primaryStage = primaryStage;
		sceneMap = new HashMap<>();
		setupConnectionScene();
		sceneMap.put("MainScene", createMainScene());  // Main Scene for after login

		primaryStage.setOnCloseRequest(t -> {
			Platform.exit();
			System.exit(0);
			if (clientConnection != null) {
				clientConnection.interrupt();
			}
		});

		primaryStage.setScene(sceneMap.get("client"));
		primaryStage.setTitle("Client - Login");
		primaryStage.show();
	}

	private void setupConnectionScene() {
		Label message = new Label("Enter Your Username");
		c1 = new TextField();
		c1.setMaxWidth(200);
		b1 = new Button("Connect");
		b1.setOnAction(e -> {
			connectToServer();
			primaryStage.setScene(sceneMap.get("MainScene"));
			primaryStage.setTitle("Connected as: " + c1.getText());
		});

		VBox loginBox = new VBox(10, message, c1, b1);
		loginBox.setAlignment(Pos.CENTER);
		loginBox.setStyle("-fx-background-color: blue; -fx-font-family: 'serif';");

		Scene loginScene = new Scene(loginBox, 300, 200);
		sceneMap.put("client", loginScene);
	}

	private void connectToServer() {
		username = c1.getText();  // Get username from TextField
		clientConnection = new Client(username, data -> {
			Platform.runLater(() -> {
				if (data instanceof Message) {
					Message msg = (Message) data;
					serverChat.getItems().add(msg.getSender() + " to " + msg.getReciever() + ": " + msg.getText());
				} else if (data instanceof ArrayList) {
					setOnlineClients((ArrayList<String>) data);
				}
			});
		});
		clientConnection.start();
	}

	private Scene createMainScene() {
		HBox rootBox = new HBox(10);
		rootBox.setStyle("-fx-background-color: blue;");

		serverChat = new ListView<>();
		TextField messageInput = new TextField();
		messageInput.setPromptText("Type a message...");
		Button sendButton = new Button("Send to All");
		sendButton.setOnAction(e -> sendMessageToAll(messageInput));

		VBox messageSection = new VBox(10);
		messageSection.getChildren().addAll(new Label("Server Chat"), serverChat, messageInput, sendButton);
		messageSection.setAlignment(Pos.CENTER);

		userList = new ListView<>();
		userList.setOnMouseClicked(event -> {
			if (event.getClickCount() == 2) {
				String selectedUser = userList.getSelectionModel().getSelectedItem();
				if (selectedUser != null) {
					showDirectMessageDialog(selectedUser);
				}
			}
		});
		VBox userListSection = new VBox(10, new Label("User List"), userList);
		userListSection.setAlignment(Pos.CENTER);

		rootBox.getChildren().addAll(userListSection, messageSection);
		return new Scene(rootBox, 500, 400);
	}

	private void sendMessageToAll(TextField messageInput) {
		String messageText = messageInput.getText();
		if (!messageText.isEmpty()) {
			Message msg = new Message(username, "All", messageText);
			clientConnection.send(msg);
			messageInput.clear();
		}
	}

	private void showDirectMessageDialog(String recipient) {
		Stage dialog = new Stage();
		dialog.setTitle("Message to " + recipient);

		VBox dialogVbox = new VBox(20);
		TextField messageInput = new TextField();
		Button sendButton = new Button("Send");

		sendButton.setOnAction(e -> {
			String messageText = messageInput.getText();
			if (!messageText.isEmpty()) {
				System.out.println(recipient);
				Message msg = new Message(username, recipient, messageText);
				clientConnection.send(msg);
				dialog.close();
			}
		});

		dialogVbox.getChildren().addAll(new Label("Enter your message:"), messageInput, sendButton);
		dialogVbox.setAlignment(Pos.CENTER);

		Scene dialogScene = new Scene(dialogVbox, 300, 200);
		dialog.setScene(dialogScene);
		dialog.showAndWait();
	}

	private void setOnlineClients(ArrayList<String> clients) {
		userList.getItems().clear();
		userList.getItems().addAll(clients);
	}
}
