package pkg29076.q6;

public class Customer extends Account {
    private String custName, em;
    private String ph;

    public Customer() {
    }

    public Customer(int id, String c, String u, String n, String co, String a, int an, String at, double b, String cn,
            String e, String p) {
        super(id, c, u, n, co, a, an, at, b);
        setCustName(cn);
        setEm(e);
        setPh(p);
    }

    public void setCustName(String n) {
        this.custName = n;
    }

    public String getCustName() {
        return custName;
    }

    public void setEm(String e) {
        if (e.endsWith("@gmail.com"))
            this.em = e;
    }

    public String getEm() {
        return em;
    }

    public void setPh(String p) {
        if (digCount(p) == 10)
            this.ph = p;
    }

    public String getPh() {
        return ph;
    }
}