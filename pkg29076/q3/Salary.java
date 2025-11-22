package pkg29076.q3;

public class Salary extends Deduction {
    private double basic;
    private double gross;
    private double net;

    public Salary() {
    }

    public Salary(int id, String cDate, String uDate, String cName, String addr, String phone, String em, String dName,
            String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig, String cont,
            int tDays, int pDays, int lDays, double h, double tr, double tax, double loan, double basic) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone, eName, eId, desig, cont,
                tDays, pDays, lDays, h, tr, tax, loan);
        this.setBasic(basic);
    }

    public void setBasic(double b) {
        if (b > 0)
            this.basic = b;
    }

    public double getBasic() {
        return this.basic;
    }

    public void setGross(double g) {
        this.gross = g;
    }

    public double getGross() {
        return this.gross;
    }

    public void setNet(double n) {
        this.net = n;
    }

    public double getNet() {
        return this.net;
    }
}