package SOLIDPrinciples.ISP.GoodCode;

import SOLIDPrinciples.ISP.BadCode.Document;

public class SimplerPrinterSupports_Scan_CopyMachine implements Scanner , Copier{

    @Override
    public void copy(Document doc) {
        System.out.println("Copying document");
    }

    @Override
    public void scan(Document doc) {
        System.out.println("Scanning document");
    }
}
