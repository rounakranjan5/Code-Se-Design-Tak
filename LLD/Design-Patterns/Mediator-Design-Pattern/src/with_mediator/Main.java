package with_mediator;

public class Main {

    public static void main(String[] args) {

        ChatRoom chatRoom=new ChatRoom();

        User jake=new User("jake",chatRoom);
        User mahli=new User("mahli",chatRoom);
        User sonny=new User("sonny",chatRoom);

        chatRoom.mute("jake","sonny");

        jake.send("Hey @all");

        System.out.println("-----------");

        sonny.sendPrivate(mahli,"Hey mahli!");
        sonny.sendPrivate(jake,"Hey jake!");

    }

}
