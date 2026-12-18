package SOLIDPrinciples.ISP.BadCode;

public interface Machine {
    public void print(Document soc);

    public void scan(Document soc);

    public void copy(Document soc);
}
