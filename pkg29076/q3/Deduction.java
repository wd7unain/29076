package pkg29076.q3;

public class Deduction extends Allowance {
    private double tax;
    private double loan;

    public Deduction() {
    }

    public Deduction(int id, String cDate, String uDate, String cName, String addr, String phone, String em,
            String dName, String dCode, String mName, String mEmail, String mPhone, String eName, int eId, String desig,
            String cont, int tDays, int pDays, int lDays, double h, double tr, double tax, double loan) {
        super(id, cDate, uDate, cName, addr, phone, em, dName, dCode, mName, mEmail, mPhone, eName, eId, desig, cont,
                tDays, pDays, lDays, h, tr);
        this.setTax(tax);
        this.setLoan(loan);
    }

    public void setTax(double t) {
        if (t >= 0)
            this.tax = t;
    }

    public double getTax() {
        return this.tax;
    }

    public void setLoan(double l) {
        if (l >= 0)
            this.loan = l;
    }

    public double getLoan() {
        return this.loan;
    }
}