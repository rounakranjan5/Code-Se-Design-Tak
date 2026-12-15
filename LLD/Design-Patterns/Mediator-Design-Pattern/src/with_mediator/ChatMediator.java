package with_mediator;

public interface ChatMediator {
    void registerUser(User user);
    void sendMessage(User sender,String msg);
    void sendPrivateMessage(User from,User to,String msg);
}
