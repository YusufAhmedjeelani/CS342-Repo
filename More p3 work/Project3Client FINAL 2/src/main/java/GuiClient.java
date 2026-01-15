/*
 CS 342 SPRING 2024
 PROFESSOR MCCARTY
 PROJECT 3: Messaging App

 Authors: Yusuf Ahmedjeelani and Usman Asghar

 NetID: yahme7 and uasgh2
*/

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.HashMap;

public class GuiClient extends Application {

	String username; // Username of the client
	TextField c1;
	Button b1;
	HashMap<String, Scene> sceneMap; // Map to store various scenes
	Client clientConnection; // Client connection to server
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

	// Setup the initial connection/login scene
	private void setupConnectionScene() {
		String imagePath = getClass().getResource("/Logo.png").toExternalForm();
		Image image = new Image(imagePath);
		ImageView imageView = new ImageView(image);
		imageView.setFitWidth(275);
		imageView.setFitHeight(300);

		Label title = new Label("Welcome to CometChat!");
		title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

		c1 = new TextField();
		c1.setPromptText("Enter Your Username:"); // Set the prompt text to what was previously in 'message'
		c1.setAlignment(Pos.CENTER);
		c1.setMaxWidth(200);
		c1.setStyle("-fx-background-color: lightgray; -fx-prompt-text-fill: black;");
		b1 = new Button("Connect");
		b1.setStyle(
				"-fx-background-color: #848a0a; " +
						"-fx-text-fill: white; " +
						"-fx-font-size: 16px; " +
						"-fx-min-width: 120px; " +
						"-fx-min-height: 40px;"
		);
		b1.setOnAction(e -> {
			connectToServer();
		});

		VBox loginBox = new VBox(10, title, imageView, c1, b1); // Removed 'message' from here
		loginBox.setAlignment(Pos.CENTER);
		loginBox.setStyle("-fx-background-color: blue; -fx-font-family: 'serif';");

		Scene loginScene = new Scene(loginBox, 500, 500);
		sceneMap.put("client", loginScene);
	}

	// Establishes the connection to the server
	private void connectToServer() {
		username = c1.getText();  // Get username from TextField
		if (username.isEmpty()) {
			invalidUsernamePopup();
			return;
		}
		clientConnection = new Client(username, data -> {
			Platform.runLater(() -> {
				if ("Username already taken".equals(data)) { //Checks to see if username is already in the server
					c1.clear();
					invalidUsernamePopup();
				}
				else { // Handle other data, such as valid connection or messages
					primaryStage.setScene(sceneMap.get("MainScene"));
					primaryStage.setTitle("Connected as: " + c1.getText());
				}
				// Check if the received data is an instance of Message.
				if (data instanceof Message) {
					Message msg = (Message) data;
					serverChat.getItems().add(msg.getSender() + " to " + msg.getReceiver() + ": " + msg.getText());
				}
                // Check if the received data is an instance of ArrayList
				else if (data instanceof ArrayList) {
					setOnlineClients((ArrayList<String>) data);
				}
			});
		});
		clientConnection.start();
	}

	// Popup for invalid username
	private void invalidUsernamePopup() {
		// Create a new Stage for the popup
		Stage popupStage = new Stage();
		popupStage.initModality(Modality.APPLICATION_MODAL); // Block input to other windows until this one is closed
		popupStage.setTitle("Invalid Username");

		// Create a label to display the message
		Label messageLabel = new Label("Invalid Username: Please try again!");
		messageLabel.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");

		Button closeButton = new Button("Close");
		closeButton.setOnAction(e -> popupStage.close());

		// Create layout and add components
		VBox layout = new VBox(20);
		layout.getChildren().addAll(messageLabel, closeButton);
		layout.setAlignment(Pos.CENTER);
		layout.setPadding(new Insets(10));
		layout.setStyle("-fx-background-color: red; -fx-font-family: 'serif';");

		// Set the scene and show the stage
		Scene scene = new Scene(layout, 300, 250);
		popupStage.setScene(scene);
		popupStage.show(); // Display the popup and wait for it to be closed before returning
	}

	// Creates the main scene for the application where chatting occurs
	private Scene createMainScene() {
		HBox rootBox = new HBox(10);
		rootBox.setStyle("-fx-background-color: blue;");

		serverChat = new ListView<>();
		serverChat.setStyle("-fx-control-inner-background: lightgray; -fx-text-fill: black;"); // Match the ListView's overall empty background color
		TextField messageInput = new TextField();
		messageInput.setPromptText("Type a message to send to all...");
		messageInput.setStyle("-fx-background-color: lightblue; -fx-text-fill: black; -fx-prompt-text-fill: black;");
		Button sendButton = new Button("Send to All");
		sendButton.setStyle(
				"-fx-background-color: #848a0a; " +
						"-fx-text-fill: white; " +
						"-fx-font-size: 12px; " +
						"-fx-min-width: 75px; " +
						"-fx-min-height: 30px;"
		);
		sendButton.setOnAction(e -> sendMessageToAll(messageInput));

		Label server = new Label("Server Chat:");
		server.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
		VBox messageSection = new VBox(10);
		messageSection.getChildren().addAll(server, serverChat, messageInput, sendButton);
		messageSection.setAlignment(Pos.CENTER);

		userList = new ListView<>();
		userList.setStyle("-fx-control-inner-background: lightgray; -fx-text-fill: black;"); // Match the ListView's overall empty background color
		userList.setOnMouseClicked(event -> {
			if (event.getClickCount() == 2) {
				String selectedUser = userList.getSelectionModel().getSelectedItem();
				if (selectedUser != null) {
					showDirectMessageDialog(selectedUser);
				}
			}
		});
		Label list = new Label("User List:");
		list.setStyle("-fx-font-size: 18px; -fx-text-fill: white;");
		VBox userListSection = new VBox(10, list, userList);
		userListSection.setAlignment(Pos.CENTER);

		rootBox.getChildren().addAll(userListSection, messageSection);
		return new Scene(rootBox, 500, 400);
	}


	// Handles sending a message to all users
	private void sendMessageToAll(TextField messageInput) {
		String messageText = messageInput.getText();
		if (!messageText.isEmpty()) {
			Message msg = new Message(username, "All", messageText);
			clientConnection.send(msg);
			messageInput.clear();
		}
	}

	// Opens a dialog for sending a direct message to a selected user
	private void showDirectMessageDialog(String recipient) {
		Stage dialog = new Stage();
		dialog.setTitle("Message to " + recipient);

		VBox dialogVbox = new VBox(20);
		TextField messageInput = new TextField();
		messageInput.setMaxWidth(250);
		messageInput.setStyle("-fx-background-color: lightgray; -fx-text-fill: black;");
		Button sendButton = new Button("Send");
		sendButton.setStyle(
				"-fx-background-color: #848a0a; " +
						"-fx-text-fill: white; " +
						"-fx-font-size: 12px; " +
						"-fx-min-width: 75px; " +
						"-fx-min-height: 30px;"
		);
		sendButton.setOnAction(e -> {
			String messageText = messageInput.getText();
			if (!messageText.isEmpty()) {
				Message msg = new Message(username, recipient, messageText);
				clientConnection.send(msg);
				dialog.close();
			}
		});
		Label label = new Label("Enter your message:");
		label.setStyle("-fx-font-size: 18px; -fx-text-fill: black;");
		dialogVbox.getChildren().addAll(label, messageInput, sendButton);
		dialogVbox.setAlignment(Pos.CENTER);
		dialogVbox.setStyle("-fx-background-color: blue;");

		Scene dialogScene = new Scene(dialogVbox, 300, 200);
		dialog.setScene(dialogScene);
		dialog.showAndWait();
	}

	private void setOnlineClients(ArrayList<String> clients) {
		userList.getItems().clear();
		userList.getItems().addAll(clients);
	}
}

