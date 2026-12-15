package without_mediator;

import java.util.ArrayList;
import java.util.List;

public class User {

    private String name;
    private List<User> peers;
    private List<String> mutedUsers;

    public User(String n){
        name=n;
        peers=new ArrayList<>();
        mutedUsers=new ArrayList<>();
    }

    public void addPeer(User user){
        peers.add(user);
    }

    public void mute(String userToMute){
        mutedUsers.add(userToMute);
    }

    public void send(String msg){
        System.out.println("** "+name+" broadcasting "+msg);

        for (User peer : peers){

            if (!isMuted(peer.name)){
                peer.receive(name,msg);
            }

        }
    }

    public boolean isMuted(String username){
        for (String name : mutedUsers){
            if (name.equals(username)) return true;
        }
        return false;
    }

    public void sendTo(User target,String msg){
        System.out.println("*** "+name+" -> "+target.name+" *** "+msg);

        if (!target.isMuted(name)){
            target.receive(name,msg);
        }
    }

    public void receive(String from,String msg){
        System.out.println(" ### "+name+" got from "+from+" "+msg);
    }

}
