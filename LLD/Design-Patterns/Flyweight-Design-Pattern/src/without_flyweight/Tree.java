package without_flyweight;

public class Tree {

    private String name;
    private String color;
    private String texture;

    private int x;
    private int y;

    public Tree(String name, String color, String texture, int x, int y) {
        this.name = name;
        this.color = color;
        this.texture = texture;
        this.x = x;
        this.y = y;
    }

    public void draw(){
        System.out.println("""
                %s tree at (%d,%d) | color : %s | texture : %s
                """.formatted(name,x,y,color,texture));
    }

}
