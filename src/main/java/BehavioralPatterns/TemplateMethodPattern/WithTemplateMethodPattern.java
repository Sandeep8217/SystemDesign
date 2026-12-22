package BehavioralPatterns.TemplateMethodPattern;

abstract  class DataParser{
    public final void parse(){
        OpenFile();
        parseData();
        CloseFile();
    }
    protected void OpenFile(){
        System.out.println("Opening File");
    }
    protected void CloseFile(){
        System.out.println("Closing File");
    }
    protected abstract void parseData();
}
class JsonParser extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing JSon data");
    }
}
class CsvParser extends DataParser{

    @Override
    protected void parseData() {
        System.out.println("Parsing CSV data");
    }
}
public class WithTemplateMethodPattern {
    public static void main(String[] args) {
        DataParser csvParser = new CsvParser();
        DataParser jsonParser = new JsonParser();

        csvParser.parse();
        jsonParser.parse();


    }
}
