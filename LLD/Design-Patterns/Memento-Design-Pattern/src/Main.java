public class Main {

    /*
        Standard Defn :

        Provides an ability to take snapshot of an object at various points in time and provide undo capabilities to a previous state.

     */

    public static void main(String[] args) {

        TextEditor editor=new TextEditor();
        History history=new History();

        editor.write("Hello");
        editor.show();// Hello
        history.save(editor.save());

        editor.show();// Hello

        editor.write("Hello world");
        editor.show();// Hello World
        history.save(editor.save());

        editor.write("World");
        editor.show();// World

        editor.restore(history.undo());
        editor.show();// Hello World

        editor.restore(history.undo());
        editor.show();// Hello

    }

}
