import java.io.Serializable;
import java.util.HashSet;


public class Message implements Serializable {
    static final long serialVersionUID = 42L;
    private String text;
    private String sender;
    private String reciever;
    String requestType;
    private HashSet<String> users;

    public Message(){};

    public Message(String sender, String reciever, String text, String requestType){
        this.sender = sender;
        this.reciever = reciever;
        this.text = text;
        this.users = new HashSet<>();
        this.requestType = requestType;
    }

    public Message(String sender, String reciever, String text, String requestType, HashSet<String> _users){
        this.sender = sender;
        this.reciever = reciever;
        this.text = text;
        this.users = _users;
        this.requestType = requestType;
    }

    public void setText(String input){
        this.text = input;
    }
    public void setSender(String input){
        this.sender = input;
    }
    public void setReciever(String input){
        this.reciever = input;
    }

    public String getText(){
        return this.text;
    }
    public String getSender(){
        return this.sender;
    }
    public String getReciever(){
        return this.reciever;
    }
}
