import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Client extends Thread{
	Socket socketClient;

	ObjectOutputStream out;
	ObjectInputStream in;

	private Consumer<Serializable> callback;
	private String username;

	// Constructor to initialize the Client object with a username and a callback function.
	Client(String username, Consumer<Serializable> call) {
		this.username = username;
		this.callback = call;
	}

	public void run() {
		try {
			socketClient= new Socket("127.0.0.1",5555); // Establish a connection to the server at localhost on port 5555.
			out = new ObjectOutputStream(socketClient.getOutputStream());  // Create the ObjectOutputStream to send data to the server.
			in = new ObjectInputStream(socketClient.getInputStream());  // Ensure data sent immediately to the server.
			socketClient.setTcpNoDelay(true);

			out.writeObject(username);

			// Listening for data from the server
			while (true) {
				Object data = in.readObject();
				if (data instanceof Message) {
					// Assume this is a message
					callback.accept((Message) data);
				} else if (data instanceof List ) {
					// Assume this is the user list
					callback.accept((ArrayList<String>) data);
				}
				else{
					callback.accept((String) data);  // If data is any other type assume it's a String and process it.
				}
			}
		}
		catch(Exception e) {}
	}


	public void send(Message data) {
		try {
			System.out.println(data.getSender());
			out.writeObject(data);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}

