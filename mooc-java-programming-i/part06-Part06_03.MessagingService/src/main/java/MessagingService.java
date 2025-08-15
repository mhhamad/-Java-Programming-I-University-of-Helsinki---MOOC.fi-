
import java.util.ArrayList;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author mahmoud
 */
public class MessagingService {

    ArrayList<Message> messages;

    public MessagingService() {
            messages = new ArrayList<>();
    }

    
    public void add(Message message) {
        if (!messages.contains(message) && (message.getContent().length() <= 280)) {
            messages.add(message);
        }
    }

    public ArrayList<Message> getMessages() {
        return messages;
    }
}
