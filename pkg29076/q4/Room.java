package pkg29076.q4;

public class Room extends Hotel {
    private int roomNumber;
    private String roomType;
    private double price;

    public Room() {
    }

    public Room(int id, String c, String u, String n, String a, String p, String e, int rn, String rt, double pr) {
        super(id, c, u, n, a, p, e);
        setRoomNumber(rn);
        setRoomType(rt);
        setPrice(pr);
    }

    public void setRoomNumber(int r) {
        this.roomNumber = r;
    }

    public int getRoomNumber() {
        return this.roomNumber;
    }

    public void setRoomType(String t) {
        this.roomType = t;
    }

    public String getRoomType() {
        return this.roomType;
    }

    public void setPrice(double p) {
        if (p > 0)
            this.price = p;
    }

    public double getPrice() {
        return this.price;
    }
}