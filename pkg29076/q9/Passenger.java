package pkg29076.q9;

public class Passenger extends Flight {
    private String pName, pass, nat;

    public Passenger() {
    }

    public Passenger(int id, String c, String u, String n, String a, String e, String fn, String d, String t, String pn,
            String ps, String na) {
        super(id, c, u, n, a, e, fn, d, t);
        setPName(pn);
        setPass(ps);
        setNat(na);
    }

    public void setPName(String n) {
        this.pName = n;
    }

    public String getPName() {
        return pName;
    }

    public void setPass(String p) {
        if (p != null && !p.isEmpty())
            this.pass = p;
    }

    public String getPass() {
        return pass;
    }

    public void setNat(String n) {
        this.nat = n;
    }

    public String getNat() {
        return nat;
    }
}