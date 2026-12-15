package without_mediator;

public class Main {

    public static void main(String[] args) {

        User user1=new User("Jake");
        User user2=new User("Mahli");
        User user3=new User("Sonny");

        user1.addPeer(user2);
        user2.addPeer(user1);

        user1.addPeer(user3);
        user3.addPeer(user1);

        user2.addPeer(user3);
        user3.addPeer(user2);

        user1.mute("Sonny");

        user1.send("Hello @All");

        user2.sendTo(user3,"Hey Sonny!");

    }

}
