package StructuralPattern.CompositePattern.Problem;

import java.util.ArrayList;
import java.util.List;

public class Folder {
    private String name;

    public Folder(String name){
        this.name = name;
    }
    List<File> folders = new ArrayList<>();

    public void addFolder(File file){
        folders.add(file);
    }

    public void showDetails(){
        System.out.println("Folder :" + name);
        for(File file : folders){
            file.showDetails();
        }
    }
}
