package pkg29076.q8;

public class Book extends Section {
    private String title, auth, isbn;

    public Book() {
    }

    public Book(int id, String c, String u, String n, String p, String l, String sn, String sc, String t, String a,
            String i) {
        super(id, c, u, n, p, l, sn, sc);
        setTitle(t);
        setAuth(a);
        setIsbn(i);
    }

    public void setTitle(String t) {
        this.title = t;
    }

    public String getTitle() {
        return title;
    }

    public void setAuth(String a) {
        this.auth = a;
    }

    public String getAuth() {
        return auth;
    }

    public void setIsbn(String i) {
        if (i.length() == 10)
            this.isbn = i;
    }

    public String getIsbn() {
        return isbn;
    }
}