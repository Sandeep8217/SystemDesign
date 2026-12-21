package BehavioralPatterns.CommandPattern;

interface Command{
    void excecute();
}

class NewBoldButton implements Command{

    public TextEditor editor;

    public NewBoldButton(TextEditor editor){
        this.editor = editor;
    }
    @Override
    public void excecute() {
        editor.boldText();
    }
}
class NewItallicButton implements Command{

    public TextEditor editor;

    public NewItallicButton(TextEditor editor){
        this.editor = editor;
    }
    @Override
    public void excecute() {
        editor.itallicText();
    }
}
class Button{
    public Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void onCLick(){
        command.excecute();
    }
}
public class WithCommandPattern {
    public static void main(String[] args) {

        TextEditor editor = new TextEditor();

        Button button = new Button();

        button.setCommand(new NewBoldButton(editor));
        button.onCLick();

        button.setCommand(new NewItallicButton(editor));
        button.onCLick();
    }
}
