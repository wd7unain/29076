package pkg29076.q7;

public final class RealEstateRecord extends Commission {
    public RealEstateRecord() {
    }

    public RealEstateRecord(int id, String c, String u, String n, String l, String p, String an, String e, String li,
            String co, String ty, double pri, String sn, String sc, String bn, String be, String ad, String te,
            double pa, String pd, double r) {
        super(id, c, u, n, l, p, an, e, li, co, ty, pri, sn, sc, bn, be, ad, te, pa, pd, r);
    }

    public void calc() {
        setComm((getPr() * getRate()) / 100);
    }

    public void display() {
        
        System.out.println("=== Real Estate Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Date: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Agency: " + getName() + ", " + getLoc() + ", " + getPh());
        System.out.println("Agent: " + getAgName() + " (" + getEm() + ")");
        System.out.println("Prop: " + getCode() + " - " + getType() + " @ " + getPr());
        System.out.println("Seller: " + getSName() + " | Buyer: " + getBName());
        System.out.println("Agreement: " + getADate() + " (" + getTerm() + ")");
        System.out.println("Payment: " + getPAmt() + " on " + getPDate());
        System.out.println("Commission: " + getComm() + " (" + getRate() + "%)");
        
    }
}