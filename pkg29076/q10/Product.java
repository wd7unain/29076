package pkg29076.q10;

public class Product extends Category {
    private String pName, pCode;
    private double price;

    public Product() {
    }

    public Product(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn, String pc,
            double pr) {
        super(id, c, u, n, a, e, cn, cc);
        setPName(pn);
        setPCode(pc);
        setPrice(pr);
    }

    public void setPName(String n) {
        this.pName = n;
    }

    public String getPName() {
        return pName;
    }

    public void setPCode(String c) {
        this.pCode = c;
    }

    public String getPCode() {
        return pCode;
    }

    public void setPrice(double p) {
        if (p > 0)
            this.price = p;
    }

    public double getPrice() {
        return price;
    }
}