package with_mediator;

public class User {
    private String name;
    private ChatMediator mediator;

    public User(String name,ChatMediator m){
        this.name=name;
        this.mediator=m;
        mediator.registerUser(this);
    }

    public String getName(){
        return name;
    }
    public void send(String msg){
        mediator.sendMessage(this,msg);
    }
    public void sendPrivate(User to,String msg){
        mediator.sendPrivateMessage(this,to,msg);
    }
    public void receive(String from,String msg){
        System.out.println(name+" recieved from "+from+" : "+msg);
    }

}
