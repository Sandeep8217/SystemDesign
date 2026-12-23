package BehavioralPatterns.MediatorPattern;
class User{
    private String name;

    public User(String name){
        this.name = name;
    }
    public void sendMsg(User recipient , String msg){
        System.out.println(name + ":  is sending " + msg + " msg to : " + recipient.getName());
    }
    public String getName(){
        return name;
    }
}
public class WithoutMediatorPattern {
    public static void main(String[] args) {
        User sandeep = new User("Sandeep");
        User shreya = new User("Shreya");

        sandeep.sendMsg(shreya , "hello sister");
        shreya.sendMsg(sandeep , "Hello brother");
    }
}
