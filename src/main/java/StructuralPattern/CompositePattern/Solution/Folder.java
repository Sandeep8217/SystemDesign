package StructuralPattern.CompositePattern.Solution;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemComponent{
    private String name;

    public Folder(String name){
        this.name = name;
    }
    List<FileSystemComponent> folders = new ArrayList<>();

    public void addComponent(FileSystemComponent component){
        folders.add(component);
    }

    public void showDetails(){
        System.out.println("Folder :" + name);
        for(FileSystemComponent component : folders){
            component.showDetails();
        }
    }
}
