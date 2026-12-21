package BehavioralPatterns.CommandPattern;

class TextEditor{
    public void boldText(){
        System.out.println("Text has been bolded");
    }
    public void itallicText(){
        System.out.println("Text has been Itallic");
    }
    public void UnderLineText(){
        System.out.println("Text has been UnderLined");
    }
}
class BoldButton{
    public TextEditor editor;

    public BoldButton(TextEditor editor){
        this.editor = editor;
    }
    public void onClick(){
        editor.boldText();
    }
}
class ItallicButton{
    public TextEditor editor;

    public ItallicButton(TextEditor editor){
        this.editor = editor;
    }
    public void onClick(){
        editor.itallicText();
    }
}
public class WithoutCommandPattern {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        BoldButton boldButton = new BoldButton(editor);
        boldButton.onClick();

        ItallicButton itallicButton = new ItallicButton(editor);
        itallicButton.onClick();
    }
}
