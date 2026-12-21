// Memento

public class EditorMemento {

    private final String content;

    public EditorMemento(String content){
        this.content=content;
    }

    String getContent(){
        return content;
    }

}
