package StructuralPattern.CompositePattern.Problem;

import java.util.Arrays;

public class FileSystem {
    public static void main(String[] args) {
        Folder folder = new Folder("My Docs");
        File file1 = new File("file1");
        File file2 = new File("file2");

        folder.addFolder(file1);
        folder.addFolder(file2);

        folder.showDetails();
    }
}
