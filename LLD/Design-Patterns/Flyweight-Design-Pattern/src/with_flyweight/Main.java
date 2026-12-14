package with_flyweight;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Tree> forest=new ArrayList<>();

        for (int i=0;i<1000;i++){
            TreeType treeType;

            if (i%2==0){
                treeType=TreeFactory.getTreeType("oak","green","oak_texture.png");
            }else{
                treeType=TreeFactory.getTreeType("pine","dark green","pine_texture.png");
            }

            Tree tree=new Tree(i,i+10,treeType);

            forest.add(tree);
        }

        System.out.println("total trees: "+forest.size());

        System.out.println("unique tree types "+TreeFactory.getTreeTypeCount());

        for (int i = 0; i < 5; i++) {
            forest.get(i).draw();
        }

    }
}
