package CreationalPattern.AbstractFactoryPattern.Solution;

interface Button{
    void render();
}

interface ScrollBar{
    void scroll();
}
class WindowButton implements Button{
    public void render(){
        System.out.println("rendering windowButton");
    }
}
class WindowScrollButton implements ScrollBar{
    public void scroll(){
        System.out.println("Scrolling WindowScrollButton");
    }
}
class MacButton implements Button{
    public void render(){
        System.out.println("rendering MacButton");
    }
}
class MacScrollButton implements ScrollBar{
    public void scroll(){
        System.out.println("Scrolling MacScrollButton");
    }
}
interface UIFactory{
    Button CreateButton();
    ScrollBar CreateScrollBar();
}
class WindowFactory implements UIFactory{

    @Override
    public Button CreateButton() {
        return new WindowButton();
    }

    @Override
    public ScrollBar CreateScrollBar() {
        return new WindowScrollButton();
    }
}

class MacOsFactory implements UIFactory{

    @Override
    public Button CreateButton() {
        return new MacButton();
    }

    @Override
    public ScrollBar CreateScrollBar() {
        return new MacScrollButton();
    }
}
public class Application {
    private Button button;
    private ScrollBar scrollBar;

    public Application(UIFactory factory){
        this.button = factory.CreateButton();
        this.scrollBar = factory.CreateScrollBar();
    }
    public void renderUi(){
        button.render();
        scrollBar.scroll();
    }
    public static void main(String[] args) {
//       UIFactory windowsFactory = new WindowFactory();
       Application app = new Application(new WindowFactory());
       app.renderUi();

        Application app1 = new Application(new MacOsFactory());
        app1.renderUi();
    }
}
