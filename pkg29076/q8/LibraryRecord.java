package pkg29076.q8;

public final class LibraryRecord extends Record {
    public LibraryRecord() {
    }

    public LibraryRecord(int id, String c, String u, String n, String p, String l, String sn, String sc, String t,
            String a, String i, String mn, int mi, String mp, String bd, String rd, double am, int da, String pd,
            String mo) {
        super(id, c, u, n, p, l, sn, sc, t, a, i, mn, mi, mp, bd, rd, am, da, pd, mo);
    }

    public void calc() {
        setTotal(getAmt() * getDays());
    }

    public void display() {
        
        System.out.println("=== Library Record ===");
        System.out.println("my student ID: 29076");
        System.out.println("ID: " + getId() + " | Date: " + getCreatedDate() + "/" + getUpdatedDate());
        System.out.println("Lib: " + getName() + ", " + getLoc() + ", " + getPh());
        System.out.println("Sec: " + getSName() + " (" + getCode() + ")");
        System.out.println("Book: " + getTitle() + " by " + getAuth() + " (ISBN: " + getIsbn() + ")");
        System.out.println("Member: " + getMName() + " (ID: " + getMId() + ", Ph: " + getMPh() + ")");
        System.out.println("Borrow: " + getBDate() + " to " + getRDate());
        System.out.println("Fine: " + getAmt() + " * " + getDays() + " days = " + getTotal());
        System.out.println("Payment: " + getMode() + " on " + getPDate());
        
    }
}