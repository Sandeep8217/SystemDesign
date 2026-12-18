package SOLIDPrinciples.ISP.GoodCode;

import SOLIDPrinciples.ISP.BadCode.Document;

public class MultiPurposeMachineSupportsAll implements Printer,Scanner , Copier{

    @Override
    public void copy(Document doc) {
        System.out.println("Copying document");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("Scanning document");
    }

    @Override
    public void print(Document doc) {
        System.out.println("Printing document");
    }
}
