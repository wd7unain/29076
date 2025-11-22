package pkg29076.q8;

public class Record extends Payment {
    private double total;

    public Record() {
    }

    public Record(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i,
            String mn, int mi, String mp, String bd, String rd, double am, int da, String pd, String mo) {
        super(id, c, u, n, p, l, sn, sc, t, a, i, mn, mi, mp, bd, rd, am, da, pd, mo);
    }

    public void setTotal(double t) {
        this.total = t;
    }

    public double getTotal() {
        return total;
    }
}