package with_flyweight;

import java.util.HashMap;
import java.util.Map;

public class TreeFactory {

    private static final Map<String,TreeType> treeTypes=new HashMap<>();

    public static TreeType getTreeType(String name,String color,String texture){

        String key=name+"_"+color+"_"+texture;

        if (!treeTypes.containsKey(key)){
            TreeType treeType=new TreeType(name,color,texture);

            treeTypes.put(key,treeType);
        }

        return treeTypes.get(key);

    }

    public static int getTreeTypeCount(){
        return treeTypes.size();
    }

}
