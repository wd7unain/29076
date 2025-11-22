package pkg29076.q4;

public class Booking extends Customer {
    private String date, checkIn, checkOut;

    public Booking() {
    }

    public Booking(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc, String bd, String ci, String co) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc);
        setDate(bd);
        setCheckIn(ci);
        setCheckOut(co);
    }

    public void setDate(String d) {
        this.date = d;
    }

    public String getDate() {
        return this.date;
    }

    public void setCheckIn(String d) {
        this.checkIn = d;
    }

    public String getCheckIn() {
        return this.checkIn;
    }

    public void setCheckOut(String d) {
        this.checkOut = d;
    }

    public String getCheckOut() {
        return this.checkOut;
    }
}