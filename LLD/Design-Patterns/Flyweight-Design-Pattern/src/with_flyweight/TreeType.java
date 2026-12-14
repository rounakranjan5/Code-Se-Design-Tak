package with_flyweight;

public class TreeType {

    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x,int y){
        System.out.println("""
                %s tree at (%d,%d) | color : %s | texture : %s
                """.formatted(name,x,y,color,texture));
    }

}
