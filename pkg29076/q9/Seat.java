package pkg29076.q9;

public class Seat extends Passenger {
    private int sNum;
    private String type;

    public Seat() {
    }

    public Seat(int id, String c, String u, String n, String a, String e, String fn, String d, String t, String pn,
            String ps, String na, int sn, String st) {
        super(id, c, u, n, a, e, fn, d, t, pn, ps, na);
        setSNum(sn);
        setType(st);
    }

    public void setSNum(int s) {
        this.sNum = s;
    }

    public int getSNum() {
        return sNum;
    }

    public void setType(String t) {
        if (t.equals("Economy") || t.equals("Business"))
            this.type = t;
    }

    public String getType() {
        return type;
    }
}