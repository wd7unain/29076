package pkg29076.q10;

public class Customer extends Product {
    private String custName, custAddr;
    private String cont;

    public Customer() {
    }

    public Customer(int id, String c, String u, String n, String a, String e, String cn, String cc, String pn,
            String pc, double pr, String cun, String cua, String cuc) {
        super(id, c, u, n, a, e, cn, cc, pn, pc, pr);
        setCustName(cun);
        setCustAddr(cua);
        setCont(cuc);
    }

    public void setCustName(String n) {
        this.custName = n;
    }

    public String getCustName() {
        return custName;
    }

    public void setCustAddr(String a) {
        this.custAddr = a;
    }

    public String getCustAddr() {
        return custAddr;
    }

    public void setCont(String c) {
        if (digCount(c) == 10)
            this.cont = c;
    }

    public String getCont() {
        return cont;
    }
}