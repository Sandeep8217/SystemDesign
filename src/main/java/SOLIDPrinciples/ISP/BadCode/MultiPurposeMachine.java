package SOLIDPrinciples.ISP.BadCode;

public class MultiPurposeMachine implements Machine{
    @Override
    public void print(Document soc) {
        System.out.println("printing document");
    }

    @Override
    public void scan(Document soc) {
        System.out.println("scanning document");
    }

    @Override
    public void copy(Document soc) {
        System.out.println("copying document");
    }
}
