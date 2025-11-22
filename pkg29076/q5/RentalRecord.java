package pkg29076.q5;

public final class RentalRecord extends Invoice {
    public RentalRecord() {
    }

    public RentalRecord(int id, String c, String u, String n, String a, String p, String bn, String bc, String vt,
            String vr, double r, String cn, String cl, String cc, String rd, String rtd, int d, double rc, double pe,
            String m, String t) {
        super(id, c, u, n, a, p, bn, bc, vt, vr, r, cn, cl, cc, rd, rtd, d, rc, pe, m, t);
    }

    public void calc() {
        setTotal(getRentC() + getPen());
    }

    public void display() {
        
        System.out.println("=== Vehicle Rental ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Date: " + getCreatedDate());
        System.out.println("Company: " + getName() + ", " + getAddr());
        System.out.println("Branch: " + getBName() + " (" + getCode() + ")");
        System.out.println("Vehicle: " + getType() + " (" + getReg() + ") @ " + getRate() + "/day");
        System.out.println("Customer: " + getCustName() + " | Lic: " + getLic());
        System.out.println("Rental: " + getRDate() + " to " + getRetDate() + " (" + getDays() + " days)");
        System.out.println("Charges: Rent " + getRentC() + " + Penalty " + getPen() + " = " + getTotal());
        System.out.println("Payment: " + getMode() + " (Txn: " + getTxn() + ")");
        
    }
}