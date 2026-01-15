/*
 CS 342 SPRING 2024
 PROFESSOR MCCARTY
 PROJECT 3: Messaging App

 Authors: Yusuf Ahmedjeelani and Usman Asghar

 NetID: yahme7 and uasgh2
*/

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Consumer;


public class Server {

	private ArrayList<ClientThread> clients = new ArrayList<>();
	private Consumer<Serializable> callback;
	HashMap<String, ClientThread> clientMap = new HashMap<>();

	// Constructor that starts the server on a new thread
	Server(Consumer<Serializable> callback) {
		this.callback = callback;
		new Thread(() -> {
			try (ServerSocket serverSocket = new ServerSocket(5555)) {
				System.out.println("Server is waiting for clients!");
				while (true) {
					Socket clientSocket = serverSocket.accept(); // Wait and accept a connection
					ClientThread clientThread = new ClientThread(clientSocket); // Create a thread for each connected client
					clients.add(clientThread); // Add the thread to list of client handlers
					clientThread.start(); // Start the client handler thread
				}
			} catch (IOException e) {
				callback.accept("Server socket did not launch: " + e.getMessage()); // Handle exceptions in server setup
			}
		}).start();
	}

	class ClientThread extends Thread {  // Inner class to handle client connections
		Socket connection;
		ObjectInputStream in;
		ObjectOutputStream out;
		String username;

		ClientThread(Socket socket) {  // Constructor for the client thread
			this.connection = socket;
		}

		public void run() {
			try {
				out = new ObjectOutputStream(connection.getOutputStream());
				in = new ObjectInputStream(connection.getInputStream());
				connection.setTcpNoDelay(true);

				// First object read should be the username
				username = (String) in.readObject();

				// Synchronize to ensure thread safety when checking and adding to the map
				synchronized(clientMap) { // Check if username is already taken
					if (clientMap.containsKey(username)) {
						out.writeObject("Username already taken");
						out.flush();  // Ensure the message is sent
						return;  // Return here to stop the thread
					}
					else {
						clientMap.put(username, this);
						callback.accept(username + " has connected.");
						broadcastUserList();
					}
				}
				// Handle receiving messages from client
				while (true) {
					Message message = (Message) in.readObject();
					broadcastMessage(message);
				}
			} catch(IOException e) {
				callback.accept(username + " has disconnected.");
			} catch(ClassNotFoundException e) {
				callback.accept("Received unknown data type from client.");  // Handle errors in message object class
			} finally {
				closeConnection(); // Close connection when done
				updateClientsOnDisconnection(); // Update client list
			}
		}

		private void broadcastMessage(Message message) {
			if (Objects.equals(message.getReceiver(), "All")) {
				// Broadcast the message to all clients.
				for (ClientThread client : clients) {
					try {
						client.out.writeObject(message);
					} catch (IOException e) {
						callback.accept("Error sending message to " + client.username);
					}
				}
				// Log the broadcast message only once, indicating it was sent by the sender to 'All'.
				// This ensures the server logs the action once per broadcast initiation.
				if (Objects.equals(message.getSender(), this.username)) {
					callback.accept(message.getSender() + " to " + message.getReceiver() + ": " + message.getText());
				}
			} else {
				// Handle the case for sending messages to a specific client
				for (ClientThread client : clients) {
					if (Objects.equals(client.username, message.getReceiver()) || Objects.equals(client.username, message.getSender())) {
						try {
							client.out.writeObject(message);
						} catch (IOException e) {
							callback.accept("Error sending message to " + client.username);
						}
					}
				}
				// Log private message here
				callback.accept(message.getSender() + " to " + message.getReceiver() + ": " + message.getText());
			}
		}

		// Send updated list of online users to all clients
		private void broadcastUserList() {
			ArrayList<String> userNames = new ArrayList<>();
			for (ClientThread client : clients) {
				userNames.add(client.username);
			}
			for (ClientThread client : clients) {
				try {
					client.out.writeObject(userNames);
				} catch (IOException e) {
					callback.accept("Error sending user list to " + client.username);
				}
			}
		}

		// Close client connections cleanly
		private void closeConnection() {
			try {
				if (out != null) out.close();
				if (in != null) in.close();
				if (connection != null) connection.close();
			} catch (IOException e) {
				callback.accept("Error closing connection for " + username);
			} finally {
				synchronized (clientMap) {
					clientMap.remove(username);
					clients.remove(this);
				}
			}
		}

		// Update other clients when a user disconnects
		private void updateClientsOnDisconnection() {
			clients.remove(this);
			broadcastUserList();
		}
	}
}





