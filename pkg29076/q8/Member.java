package pkg29076.q8;

public class Member extends Book {
    private String mName;
    private int mId;
    private String mPh;

    public Member() {
    }

    public Member(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i,
            String mn, int mi, String mp) {
        super(id, c, u, n, p, l, sn, sc, t, a, i);
        setMName(mn);
        setMId(mi);
        setMPh(mp);
    }

    public void setMName(String n) {
        this.mName = n;
    }

    public String getMName() {
        return mName;
    }

    public void setMId(int i) {
        if (i > 0)
            this.mId = i;
    }

    public int getMId() {
        return mId;
    }

    public void setMPh(String p) {
        if (digCount(p) == 10)
            this.mPh = p;
    }

    public String getMPh() {
        return mPh;
    }
}