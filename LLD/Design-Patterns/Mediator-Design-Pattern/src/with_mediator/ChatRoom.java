package with_mediator;

import java.util.*;

public class ChatRoom implements ChatMediator{

    private List<User> users=new ArrayList<>();
    private Map<String, Set<String>> mutedUsers=new HashMap<>();

    public void mute(String user,String mutedUser){
        mutedUsers.putIfAbsent(user,new HashSet<>());
        mutedUsers.get(user).add(mutedUser);
    }

    private boolean isMuted(String user,String mutedUser){
        return mutedUsers.containsKey(user) && mutedUsers.get(user).contains(mutedUser);
    }

    @Override
    public void registerUser(User user) {
        users.add(user);
    }

    @Override
    public void sendMessage(User sender, String msg) {
        System.out.println(sender.getName()+" broadcasts: "+msg);

        for (User user : users){
            if (user!=sender && !isMuted(sender.getName() ,user.getName())){
                user.receive(sender.getName(),msg);
            }
        }
    }

    @Override
    public void sendPrivateMessage(User from, User to, String msg) {

        if (!users.contains(to)){
            System.out.println("User not found");
            return;
        }

        if (isMuted(from.getName(), to.getName())){
            System.out.println("Message is muted!");
            return;
        }

        to.receive(from.getName(),msg);

    }
}
