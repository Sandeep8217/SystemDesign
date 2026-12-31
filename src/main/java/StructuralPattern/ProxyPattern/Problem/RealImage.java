package StructuralPattern.ProxyPattern.Problem;

public class RealImage implements Image{
    private String fileName;
    public RealImage(String fileName){
        this.fileName = fileName;
//        loadImageFromDisk();
    }
    public void loadImageFromDisk(){
        System.out.println("Loading image from disk " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
        loadImageFromDisk();
    }
}
