package BehavioralPatterns.momentoPattern;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();

        editor.write("hello Sandeep");
        editor.write("How are you");

        System.out.println(editor.getContent());
    }
}
