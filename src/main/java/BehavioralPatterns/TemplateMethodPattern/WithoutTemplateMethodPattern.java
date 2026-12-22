package BehavioralPatterns.TemplateMethodPattern;

import java.sql.SQLOutput;

class CSVParser{
    public void parse(){
        openFile();
        System.out.println("Parsing the CSV File");
        closeFile();
    }
    public void openFile(){
        System.out.println("Opening the csv file");
    }
    public void closeFile(){
        System.out.println("Closing the csv file");
    }
}
class JSONParser{
    public void parse(){
        openFile();
        System.out.println("Parsing the JSON File");
        closeFile();
    }
    public void openFile(){
        System.out.println("Opening the json file");
    }
    public void closeFile(){
        System.out.println("Closing the json file");
    }
}
public class WithoutTemplateMethodPattern {
    public static void main(String[] args) {
        JSONParser jsonParser = new JSONParser();
        CSVParser csvParser = new CSVParser();

        jsonParser.parse();
        csvParser.parse();
    }
}
