package BehavioralPatterns.momentoPattern;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        CareTaker careTaker = new CareTaker();

        editor.write("hello Sandeep");
        careTaker.saveState(editor);
        editor.write("hello Shreya");
        careTaker.saveState(editor);

        editor.write("How are you");
        careTaker.saveState(editor);

        careTaker.undo(editor);
//        careTaker.undo(editor);

        System.out.println(editor.getContent());
    }
}
