package BehavioralPatterns.MediatorPattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator{
    void sendMsg(ChatUser user , String msg);
    void addUser(ChatUser user);
}
class ChatRoom implements ChatMediator{

    private List<ChatUser> users;

    public ChatRoom(){
        this.users = new ArrayList<>();
    }

    @Override
    public void sendMsg(ChatUser sender, String msg) {
        for(ChatUser user : users){
            if(user != sender){
                user.reciveMsg(msg , sender);
            }
        }
    }

    @Override
    public void addUser(ChatUser user) {
        users.add(user);
    }
}
class ChatUser{
    private final String name;
    private final ChatMediator chatMediator;

    public ChatUser(String name , ChatMediator chatMediator){
        this.name = name;
        this.chatMediator = chatMediator;
    }
    public void sendMsg(String msg){
        System.out.println(this.name + " : sending a msg : " + msg);
        chatMediator.sendMsg(this , msg);
    }
    public String getName(){
        return name;
    }
    public  void reciveMsg(String msg , ChatUser sender){
        System.out.println(this.name + " : received msg : " + msg + " from " + sender.getName());
    }
}
public class WithMediatorPattern {
    public static void main(String[] args) {
        ChatMediator chatRoom = new ChatRoom();
        ChatUser sandeep = new ChatUser("Sandeep" , chatRoom);
        ChatUser shreya = new ChatUser("Shreya" , chatRoom);
        ChatUser shreyas = new ChatUser("Shreyas" , chatRoom);

        chatRoom.addUser(sandeep);
        chatRoom.addUser(shreya);
        chatRoom.addUser(shreyas);
        System.out.println("My ChatRoom");
        sandeep.sendMsg("Hello EveryOne!!!");

    }
}
