package pkg29076.q6;

public final class AccountRecord extends Payment {
    private double interest;

    public AccountRecord() {
    }

    public AccountRecord(int id, String c, String u, String n, String co, String a, int an, String at, double b,
            String cn, String e, String p, int ti, String tt, double am, double da, String dd, double wa, String wd,
            double la, double r, double du, double pa, String pd) {
        super(id, c, u, n, co, a, an, at, b, cn, e, p, ti, tt, am, da, dd, wa, wd, la, r, du, pa, pd);
    }

    public void calculateInterest() {
        this.interest = (getLAmt() * getRate() * getDur()) / 100;
    }

    public void display() {
        
        System.out.println("=== Banking Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Dates: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Bank: " + getName() + " (" + getCode() + ") " + getAddr());
        System.out.println("Acc: " + getAccNum() + " (" + getType() + ") Bal: " + getBal());
        System.out.println("Cust: " + getCustName() + " (" + getEm() + ")");
        System.out.println("Txn: " + getTid() + " " + getTType() + " " + getAmt());
        System.out.println("Dep: " + getDepAmt() + " | With: " + getWAmt());
        System.out.println("Loan: " + getLAmt() + " @ " + getRate() + "% for " + getDur() + " yrs");
        System.out.println("Interest: " + interest);
        
    }
}