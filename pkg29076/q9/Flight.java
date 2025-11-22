package pkg29076.q9;

public class Flight extends Airline {
    private String fNum, dest, time;

    public Flight() {
    }

    public Flight(int id, String c, String u, String n, String a, String e, String fn, String d, String t) {
        super(id, c, u, n, a, e);
        setFNum(fn);
        setDest(d);
        setTime(t);
    }

    public void setFNum(String f) {
        this.fNum = f;
    }

    public String getFNum() {
        return fNum;
    }

    public void setDest(String d) {
        this.dest = d;
    }

    public String getDest() {
        return dest;
    }

    public void setTime(String t) {
        this.time = t;
    }

    public String getTime() {
        return time;
    }
}