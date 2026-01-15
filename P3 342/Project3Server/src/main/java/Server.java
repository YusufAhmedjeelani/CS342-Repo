import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Objects;
import java.util.function.Consumer;


public class Server {


	private ArrayList<ClientThread> clients = new ArrayList<>();
	private Consumer<Serializable> callback;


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
				callback.accept(username + " has connected.");
				broadcastUserList();


				while (true) {
					Message message = (Message) in.readObject();
					broadcastMessage(message);
				}
			} catch (IOException e) {
				callback.accept(username + " has disconnected.");
			} catch (ClassNotFoundException e) {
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
			}
			else{
				for (ClientThread client : clients) {
					if(Objects.equals(client.username, message.getReciever()))
						try {
							client.out.writeObject(message);
						} catch (IOException e) {
							callback.accept("Error sending message to " + client.username);
						}
				}

			}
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


