package without_flyweight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Tree> forest=new ArrayList<>();

        for (int i=0;i<1000;i++){
            Tree tree;

            if (i%2==0){
                tree=new Tree("oak","green","oak_texture.png",i,i+10);
            }

            else{
                tree=new Tree("pine","dark green","pine_texture.png",i,i+10);
            }

            forest.add(tree);
        }

        System.out.println("Total Trees: "+forest.size());

        for (int i=0;i<5;i++){
            forest.get(i).draw();
        }
    }
}
