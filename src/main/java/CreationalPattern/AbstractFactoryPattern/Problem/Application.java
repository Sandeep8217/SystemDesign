package CreationalPattern.AbstractFactoryPattern.Problem;
class WindowButton{
    public void render(){
        System.out.println("rendering windowButton");
    }
}
class WindowScrollButton{
    public void scroll(){
        System.out.println("Scrolling WindowScrollButton");
    }
}
class MacButton{
    public void render(){
        System.out.println("rendering MacButton");
    }
}
class MacScrollButton{
    public void scroll(){
        System.out.println("Scrolling MacScrollButton");
    }
}
public class Application {
    public static void main(String[] args) {
        WindowButton windowButton = new WindowButton();
        WindowScrollButton windowScrollButton = new WindowScrollButton();

        windowButton.render();
        windowScrollButton.scroll();
    }
}
