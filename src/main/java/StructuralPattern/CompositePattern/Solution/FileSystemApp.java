package StructuralPattern.CompositePattern.Solution;

public class FileSystemApp {
    public static void main(String[] args) {
        Folder folder = new Folder("Main Folder");
        FileSystemComponent file1 = new File("File1");
        FileSystemComponent file2 = new File("File2");

        folder.addComponent(file1);
        folder.addComponent(file2);

        Folder subFolder = new Folder("SubFolder");
        FileSystemComponent file3 = new File("File3");

        subFolder.addComponent(file3);
        folder.addComponent(subFolder);

        folder.showDetails();
    }
}
