package SOLIDPrinciples.ISP.BadCode;

public class SimplePrintingMachine implements Machine{
    @Override
    public void print(Document soc) {
        System.out.println("printing document");
    }

    @Override
    public void scan(Document soc) {
        throw new UnsupportedOperationException("Scan not Supported");
    }

    @Override
    public void copy(Document soc) {
        throw new UnsupportedOperationException("Copy not Supported");
    }
}
