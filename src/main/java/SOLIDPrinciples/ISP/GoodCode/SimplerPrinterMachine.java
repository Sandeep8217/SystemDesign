package SOLIDPrinciples.ISP.GoodCode;

import SOLIDPrinciples.ISP.BadCode.Document;

public class SimplerPrinterMachine implements Printer{
    @Override
    public void print(Document doc) {
        System.out.println("printing document");
    }
}
