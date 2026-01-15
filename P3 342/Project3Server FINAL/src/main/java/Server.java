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


	Server(Consumer<Serializable> callback) {
		this.callback = callback;
		new Thread(() -> {
			try (ServerSocket serverSocket = new ServerSocket(5555)) {
				System.out.println("Server is waiting for clients!");
				while (true) {
					Socket clientSocket = serverSocket.accept();
					ClientThread clientThread = new ClientThread(clientSocket);
					clients.add(clientThread);
					clientThread.start();
				}
			} catch (IOException e) {
				callback.accept("Server socket did not launch: " + e.getMessage());
			}
		}).start();
	}

	class ClientThread extends Thread {
		Socket connection;
		ObjectInputStream in;
		ObjectOutputStream out;
		String username;

		ClientThread(Socket socket) {
			this.connection = socket;
		}

		public void run() {
			try {
				out = new ObjectOutputStream(connection.getOutputStream());
				in = new ObjectInputStream(connection.getInputStream());
				connection.setTcpNoDelay(true);

				// First object read should be the username
				username = (String) in.readObject();

				// Check uniqueness of username immediately after receiving it
				if (clientMap.containsKey(username)) {
					out.writeObject("Username already taken");
					out.flush();  // Ensure the message is sent before closing
					return;  // Close the thread if username is taken
				} else {
					// Synchronize to ensure thread safety when adding to the map
					synchronized(clientMap) {
						if (!clientMap.containsKey(username)) {
							clientMap.put(username, this);  // 'this' refers to the current ClientThread instance
							callback.accept(username + " has connected.");
							broadcastUserList();
						} else {
							out.writeObject("Username already taken");
							out.flush();
							return;
						}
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
				callback.accept("Received unknown data type from client.");
			} finally {
				closeConnection();
				updateClientsOnDisconnection();
			}
		}

		private void broadcastMessage(Message message) {
			if(Objects.equals(message.getReciever(), "All")) {


				for (ClientThread client : clients) {
					try {
						client.out.writeObject(message);
					} catch (IOException e) {
						callback.accept("Error sending message to " + client.username);
					}
				}
				callback.accept(message.getSender() + " to " + message.getReciever() +": " +message.getText());
			}
			else{
				for (ClientThread client : clients) {
					if (Objects.equals(client.username, message.getReciever()) ||(Objects.equals(client.username, message.getSender())))
						try {
							client.out.writeObject(message);
						} catch (IOException e) {
							callback.accept("Error sending message to " + client.username);
						}
				}
			}
			callback.accept(message.getSender() + " to " + message.getReciever() + ": " + message.getText());
		}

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

		private void closeConnection() {
			try {
				in.close();
				out.close();
				connection.close();
			} catch (IOException e) {
				callback.accept("Error closing connection for " + username);
			}
		}

		private void updateClientsOnDisconnection() {
			clients.remove(this);
			broadcastUserList();
		}
	}
}





