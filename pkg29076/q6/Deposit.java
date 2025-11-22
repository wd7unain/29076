package pkg29076.q6;

public class Deposit extends Transaction {
    private double depAmt;
    private String dDate;

    public Deposit() {
    }

    public Deposit(int id, String c, String u, String n, String co, String a, int an, String at, double b, String cn,
            String e, String p, int ti, String tt, double am, double da, String dd) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p, ti, tt, am);
        setDepAmt(da);
        setDDate(dd);
    }

    public void setDepAmt(double a) {
        if (a > 0)
            this.depAmt = a;
    }

    public double getDepAmt() {
        return depAmt;
    }

    public void setDDate(String d) {
        this.dDate = d;
    }

    public String getDDate() {
        return dDate;
    }
}