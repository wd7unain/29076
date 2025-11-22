package pkg29076.q4;

public class Feedback extends Bill {
    private int rating;
    private String comments;

    public Feedback() {
    }

    public Feedback(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr,
            String cn, String ce, String cc, String bd, String ci, String co, String sn, double sco, String m,
            String pd, double rc, double sc, int r, String comm) {
        super(id, c, u, n, a, p, e, rn, rt, pr, cn, ce, cc, bd, ci, co, sn, sco, m, pd, rc, sc);
        setRating(r);
        setComments(comm);
    }

    public void setRating(int r) {
        if (r >= 1 && r <= 5)
            this.rating = r;
    }

    public int getRating() {
        return this.rating;
    }

    public void setComments(String c) {
        this.comments = c;
    }

    public String getComments() {
        return this.comments;
    }
}